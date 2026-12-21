package pl.olafcio.avoid_impl.mixin;

import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.debug_f3.event.DebugHUDPanelFilterEvent;
import pl.olafcio.avoid.net.debug_f3.panel.Element;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid_impl.net.chat.converter.COToNative;
import pl.olafcio.avoid_impl.net.debug_f3.DebugHUD;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

@Mixin(DebugScreenOverlay.class)
public class DebugScreenOverlayMixin {
    @Inject(at = @At("RETURN"), method = "getGameInformation")
    public void getGameInformation(CallbackInfoReturnable<List<String>> cir) {
        var strings = cir.getReturnValue();

        // This is invoked first (before getSystemInformation)
        initPanels();

        for (var panel : out.entrySet()) {
            if (panel.getKey().side() == Panel.Side.LEFT) {
                strings.add("");
                panel.getValue().lines().stream()
                                        .map(COToNative::from)
                                        .map(Component::getString)
                                        .forEach(strings::add);
            }
        }
    }

    @Unique
    private final HashMap<Panel, DebugHUDPanelFilterEvent.RenderPanel> out
            = new HashMap<>();

    @Unique
    private void initPanels() {
        out.clear();

        for (var entry : DebugHUD.map.entrySet())
            out.put(entry.getValue(), new DebugHUDPanelFilterEvent.RenderPanel(
                    entry.getKey(),
                    (List<BaseComponent<?>>)
                    (List<?>) entry.getValue().groups().stream()
                                                       .flatMap(g -> Arrays.stream(g.display()))
                                                       .map(Element::getText)
                                                       .toList()
            ));

        var event = new DebugHUDPanelFilterEvent(out);
        EventManager.fire(event);
    }

    @Inject(at = @At("RETURN"), method = "getSystemInformation")
    public void getSystemInformation(CallbackInfoReturnable<List<String>> cir) {
        var strings = cir.getReturnValue();

        for (var panel : out.entrySet()) {
            if (panel.getKey().side() == Panel.Side.RIGHT) {
                strings.add("");
                panel.getValue().lines().stream()
                                        .map(COToNative::from)
                                        .map(Component::getString)
                                        .forEach(strings::add);
            }
        }
    }
}
