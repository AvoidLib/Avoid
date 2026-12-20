package pl.olafcio.avoid_impl.mixin;

import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.olafcio.avoid.net.debug_f3.DebugHUD;
import pl.olafcio.avoid.net.debug_f3.panel.Element;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid_impl.net.chat.converter.COToNative;

import java.util.Arrays;
import java.util.List;

@Mixin(DebugScreenOverlay.class)
public class DebugScreenOverlayMixin {
    @Inject(at = @At("RETURN"), method = "getGameInformation")
    public void getGameInformation(CallbackInfoReturnable<List<String>> cir) {
        var strings = cir.getReturnValue();

        for (var panel : DebugHUD.getPanels())
            if (panel.side() == Panel.Side.LEFT) {
                strings.add("");
                panel.groups().stream()
                              .flatMap(g -> Arrays.stream(g.display()))
                              .map(Element::getText)
                              .map(COToNative::from)
                              .map(Component::getString)
                              .forEach(strings::add);
            }
    }

    @Inject(at = @At("RETURN"), method = "getSystemInformation")
    public void getSystemInformation(CallbackInfoReturnable<List<String>> cir) {
        var strings = cir.getReturnValue();

        for (var panel : DebugHUD.getPanels())
            if (panel.side() == Panel.Side.RIGHT) {
                strings.add("");
                panel.groups().stream()
                              .flatMap(g -> Arrays.stream(g.display()))
                              .map(Element::getText)
                              .map(COToNative::from)
                              .map(Component::getString)
                              .forEach(strings::add);
            }
    }
}
