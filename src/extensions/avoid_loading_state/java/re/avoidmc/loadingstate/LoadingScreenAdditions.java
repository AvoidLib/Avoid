package re.avoidmc.loadingstate;

import pl.olafcio.avoid.mods.event.EventHandler;
import pl.olafcio.avoid.mods.events_loader.AllModsLoadedEvent;
import pl.olafcio.avoid.mods.events_loader.ModBeforeLoadEvent;
import pl.olafcio.avoid.mods.events_loader.ModEnablingEvent;
import pl.olafcio.avoid.mods.events_loader.ModLoadedEvent;
import pl.olafcio.avoid.mods.events_loader.error.ModErrorEvent;
import pl.olafcio.avoid.mods.events_loader.error.ModFatalEvent;
import pl.olafcio.avoid.mods.events_stage.RegistryContentEvent;
import pl.olafcio.avoid.mods.events_stage.RegistryFrozenEvent;
import pl.olafcio.avoid.net.chat.component.Components;
import pl.olafcio.avoid.net.client.Client;
import pl.olafcio.avoid.net.client.options.Options;
import pl.olafcio.avoid.net.client_loading.event.ClientLoadingScreenRenderMojangEvent;
import pl.olafcio.avoid.net.screen.event.ScreenOpenEvent;
import pl.olafcio.avoid.net.util.easing_float.Easing;

import java.awt.*;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public final class LoadingScreenAdditions {
    private static final LinkedHashMap<State, String> state
                   = new LinkedHashMap<>();

    private static final LinkedHashMap<String, Message> history
                   = new LinkedHashMap<>();

    private static final class Message {
        public final long addTime;
        public       int offset;

        private Message(long addTime, int offset) {
            this.addTime = addTime;
            this.offset = offset;
        }
    }

    private static void addHistory(String text) {
        history.put(text, new Message(System.currentTimeMillis(), history.isEmpty() ? 0 : history.values().stream().findFirst().orElseThrow().offset - 35));
    }

    private record State(String name, AtomicInteger progress) {
        public State(String name) {
            this(name, new AtomicInteger());
        }

        public static final State MAIN = new State("main");
        public static final State MODLOADING = new State("modloading");
        public static final State REGISTRY = new State("registry");
        public static final State ERROR = new State("error");
    }

    static {
        state.put(State.MAIN, "Modloading");
    }

    @EventHandler
    public static void onRegistryContent(RegistryContentEvent event) {
        state.put(State.REGISTRY, "Registry freezing");
    }

    @EventHandler
    public static void onRegistryFrozen(RegistryFrozenEvent event) {
        state.remove(State.MODLOADING);
        state.put(State.REGISTRY, "Registry frozen");
    }

    @EventHandler
    public static void onModLoading(ModBeforeLoadEvent event) {
        state.put(State.MODLOADING, "Loading " + event.id());
    }

    @EventHandler
    public static void onModLoaded(ModLoadedEvent event) {
        addHistory("Loaded " + event.meta().id());
    }

    @EventHandler
    public static void onAllModsLoaded(AllModsLoadedEvent event) {
        state.remove(State.REGISTRY);
        state.remove(State.MODLOADING);
        state.put(State.MAIN, "All addons have been loaded");
    }

    @EventHandler
    public static void onModEnabling(ModEnablingEvent event) {
        state.put(State.MODLOADING, "Enabling " + event.meta().id());
    }

    @EventHandler
    public static void onModError(ModErrorEvent event) {
        state.put(State.ERROR, "Error occurred while loading mod '%s'".formatted(event.modInstance().metadata().id()));
    }

    @EventHandler
    public static void onModFatal(ModFatalEvent event) {
        state.put(State.ERROR, "Fatal error occurred while loading mod '%s'".formatted(event.modInstance().metadata().id()));
    }

    private static int loaded = 0;

    @EventHandler
    public static void onScreen(ScreenOpenEvent event) {
        loaded++;
    }

    @EventHandler(ignoreCancelled = true)
    public static void onLoading(ClientLoadingScreenRenderMojangEvent event) {
        if (loaded >= 3)
            return;

        if (!state.isEmpty()) {
            event.ctx().matrixStack().pushMatrix();
            event.ctx().matrixStack().scale(0.8F);

            event.ctx().drawString(Client.getFont(), Components.literal("Loading AvoidModLoader")
                                                               .bold(true), 6, 5, new Color(0x616161).getRGB(), false);

            int offset = (int)((3 + Client.getFont().height()) / .8F);

            for (var entry : state.entrySet()) {
                int h = (int)((8 + Client.getFont().height()) / .8F);
                int w = 205;

                //TODO Real progress lmao
                event.ctx().fill(5, offset, 5 + Math.min(w, entry.getKey().progress().getAndAdd(3)), offset + h, new Color(0xC54848).getRGB());
                event.ctx().renderOutline(5, offset, w, h, new Color(0x7A7A7A).getRGB());

                event.ctx().matrixStack().pushMatrix();
                event.ctx().matrixStack().scale(1.1F);
                event.ctx().drawCenteredString(
                        Client.getFont(),
                        entry.getValue().trim(),
                        (int)(5/1.1F) + (int)((w / 2F)/1.1F),  //<- this code, wtf is this code
                        (int) ((offset + 3)/1.1F) + 4,
                        new Color(0xC3C3C3).getRGB(),
                        false
                );
                event.ctx().matrixStack().popMatrix();

                offset += h + 4;
            }

            event.ctx().matrixStack().popMatrix();
        }

        int i = 1;

        for (var element : history.entrySet()) {
            event.ctx().matrixStack().pushMatrix();
            event.ctx().matrixStack().translate(0, element.getValue().offset++ / 2F);

            event.ctx().drawString(
                    Client.getFont(),
                    element.getKey(),
                    6, (event.ctx().getHeight()/Math.max(2, Options.guiScaling.get())) - (6 - Client.getFont().height()) * i,
                    new Color(139 / 255F, 139 / 255F, 139 / 255F, Easing.QUINT_IN.apply(Math.clamp((System.currentTimeMillis() - (element.getValue().addTime + 2000)) / 1500F, 0, 1))).getRGB(),
                    false
            );

            event.ctx().matrixStack().popMatrix();

            i++;
        }
    }
}
