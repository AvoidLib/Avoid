package pl.olafcio.avoid_impl.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.components.spectator.SpectatorGui;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.gui.event.RenderHotbarEvent;
import pl.olafcio.avoid_impl.mixin.accessors.ISpectatorGui;
import pl.olafcio.avoid_impl.net.fog.delta.TickTrackerNative;
import pl.olafcio.avoid_impl.net.screen.DrawerNative;

@Mixin(Hud.class)
public class HudMixin {
    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;extractItemHotbar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"), method = "extractHotbarAndDecorations", cancellable = true)
    public void extractHotbar(GuiGraphicsExtractor guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        var event = new RenderHotbarEvent(
                DrawerNative.create(guiGraphics),
                TickTrackerNative.create(deltaTracker),
                1f
        );

        EventManager.fire(event);

        if (event.isCancelled())
            ci.cancel();
    }

    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/spectator/SpectatorGui;extractHotbar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V"), method = "extractHotbarAndDecorations", cancellable = true)
    public void extractHotbar__spectator(GuiGraphicsExtractor guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        var event = new RenderHotbarEvent(
                DrawerNative.create(guiGraphics),
                TickTrackerNative.create(deltaTracker),
                ((ISpectatorGui) spectatorGui).avoid$getHotbarAlpha()
        );

        EventManager.fire(event);

        if (event.isCancelled())
            ci.cancel();
    }

    @Shadow
    @Final
    private SpectatorGui spectatorGui;
}
