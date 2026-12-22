package pl.olafcio.avoid_impl.mixin;

import net.minecraft.client.gui.components.SplashRenderer;
import net.minecraft.client.resources.SplashManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.chat.component.Components;
import pl.olafcio.avoid.net.client.event.ClientSplashTextEvent;
import pl.olafcio.avoid_impl.net.chat.converter.COToNative;

@Mixin(SplashManager.class)
public class SplashManagerMixin {
    @Inject(at = @At("RETURN"), method = "getSplash", cancellable = true)
    public void getSplash(CallbackInfoReturnable<SplashRenderer> cir) {
        var spl = cir.getReturnValue();
        if (spl == null)
            return;

        var orig = Components.literal(spl.splash);
        var event = new ClientSplashTextEvent(orig);

        EventManager.fire(event);

        if (event.getSplash() != orig)
            cir.setReturnValue(new SplashRenderer(COToNative.from(event.getSplash()).getString()));
    }
}
