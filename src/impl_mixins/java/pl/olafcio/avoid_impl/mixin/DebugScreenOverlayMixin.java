package pl.olafcio.avoid_impl.mixin;

import com.google.common.base.CaseFormat;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.chat.component.Components;
import pl.olafcio.avoid.net.debug_f3.event.DebugHUDPanelFilterEvent;
import pl.olafcio.avoid.net.debug_f3.panel.ElementGroup;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid_impl.net.chat.converter.COToNative;
import pl.olafcio.avoid_impl.net.debug_f3.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static pl.olafcio.avoid_impl.mixinclass.DebugScreenOverlayStatic.*;

@Mixin(DebugScreenOverlay.class)
public class DebugScreenOverlayMixin {
    @WrapOperation(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/debug/DebugScreenEntry;display(Lnet/minecraft/client/gui/components/debug/DebugScreenDisplayer;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/level/chunk/LevelChunk;Lnet/minecraft/world/level/chunk/LevelChunk;)V", ordinal = 0), method = "render")
    public void render__display(DebugScreenEntry instance, net.minecraft.client.gui.components.debug.DebugScreenDisplayer debugScreenDisplayer, Level level, LevelChunk alevelChunk, LevelChunk blevelChunk, Operation<Void> original) {
        debugEntry = instance;
        original.call(instance, debugScreenDisplayer, level, alevelChunk, blevelChunk);
    }

    @WrapOperation(at = @At(value = "NEW", target = "()Ljava/util/LinkedHashMap;", ordinal = 0), method = "render")
    @SuppressWarnings({"unchecked", "rawtypes"})
    public LinkedHashMap render__groups(Operation<LinkedHashMap> original) {
        var val = original.call();

        groups = (Map<Identifier, Collection<?>>) val;

        return val;
    }

    @Inject(at = @At("HEAD"), method = "render")
    public void render(GuiGraphics guiGraphics, CallbackInfo ci) {
        for (var value : owners.values())
            value.clear();
    }

    @Inject(at = @At(value = "INVOKE", target = "Ljava/util/Map;values()Ljava/util/Collection;", ordinal = 0), method = "render")
    public void render__displayBsFinished(
            GuiGraphics guiGraphics,
            CallbackInfo ci,
            @Local Map<Identifier, Collection<Object>> map
    ) {
        var removed = new AtomicReference<List<Identifier>>();

        var out = new HashMap<Panel, DebugHUDPanelFilterEvent.RenderPanel>() {
            @Override
            public DebugHUDPanelFilterEvent.RenderPanel put(Panel panel, DebugHUDPanelFilterEvent.RenderPanel info) {
                if (removed.get() != null)
                    throw new UnsupportedOperationException("Cannot put panels during DebugHUDPanelFilterEvent");

                return super.put(panel, info);
            }

            @Override
            public DebugHUDPanelFilterEvent.RenderPanel remove(Object key) {
                var val = super.remove(key);
                if (val != null)
                    removed.get().add(((NativeRenderPanel) val).id);

                return val;
            }

            @Override
            public boolean remove(Object key, Object value) {
                if (super.remove(key, value)) {
                    removed.get().add(((NativeRenderPanel) value).id);
                    return true;
                }

                return false;
            }
        };

        for (var entry : map.entrySet()) {
            Panel panel = null;

            var screenEntries = owners.get(entry.getKey());
            for (var screenEntry : screenEntries) {
                if (screenEntry instanceof AvoidDebugScreenEntry avoid) {
                    panel = avoid.panel();
                }
            }

            if (panel == null) {
                var screenEntry = screenEntries.getFirst();
                var ctg = Identification.of("minecraft:screen_text");

                for (var mentry : DebugHUD.categories.entrySet()) {
                    if (mentry.getValue().mc() == screenEntry.category()) {
                        ctg = mentry.getKey();
                        break;
                    }
                }

                panel = new Panel(
                        Arrays.stream(entry.getKey().getPath()
                                                    .split("_"))
                                                    .map(e -> Character.toUpperCase(e.charAt(0)) + e.substring(1))
                                                    .collect(Collectors.joining(" ")),
                        0,
                        Panel.Side.LEFT, ctg,
                        screenEntries.stream().map(screenEntry_ -> {
                            for (var mentry : DebugScreenEntries.ENTRIES_BY_ID.entrySet())
                                if (mentry.getValue().equals(screenEntry_))
                                    return ElementGroupNative.convert(mentry.getKey(), screenEntry_);

                            return ElementGroupNative.convert(Identifier.fromNamespaceAndPath("avoid", "missingno"), screenEntry_);
                        }).toArray(ElementGroup[]::new)
                );
            }

            var lines = (List<Object>) entry.getValue();
            var linecomps = new ArrayList<BaseComponent<?>>();

            for (var line : lines)
                if (line instanceof String str)
                    linecomps.add(Components.literal(str));
                else
                    linecomps.add((BaseComponent<?>) line);

            out.put(panel, new NativeRenderPanel(entry.getKey(), linecomps));

            int i = 0;

            for (var line : lines) {
                if (line instanceof BaseComponent<?> cmp)
                    lines.set(i, COToNative.from(cmp)
                                           .getString());

                i++;
            }
        }

        var list = new ArrayList<Identifier>();
        removed.set(list);

        var event = new DebugHUDPanelFilterEvent(out);

        EventManager.fire(event);

        for (var rm : removed.get())
            map.remove(rm);
    }

    @Mixin(targets = "net.minecraft.client.gui.components.DebugScreenOverlay$1")
    static abstract class DebugScreenDisplayerMixin implements IRichDebugScreen {
        @Override
        public void avoid$addToGroup(Identifier identifier, Collection<BaseComponent<?>> components) {
            groups.put(identifier, components);
            owners.computeIfAbsent(identifier, y -> new ArrayList<>()).add(debugEntry);
        }

        @Inject(at = @At("HEAD"), method = "addToGroup(Lnet/minecraft/resources/Identifier;Ljava/lang/String;)V")
        public void addToGroup(Identifier identifier, String string, CallbackInfo ci) {
            owners.computeIfAbsent(identifier, z -> new ArrayList<>()).add(debugEntry);
        }

        @Inject(at = @At("HEAD"), method = "addToGroup(Lnet/minecraft/resources/Identifier;Ljava/util/Collection;)V")
        public void addToGroup_col(Identifier identifier, Collection<String> collection, CallbackInfo ci) {
            owners.computeIfAbsent(identifier, z -> new ArrayList<>()).add(debugEntry);
        }
    }
}
