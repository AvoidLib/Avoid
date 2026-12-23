package pl.olafcio.avoid_impl.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.spectator.SpectatorGui;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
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
import pl.olafcio.avoid.net.gui.event.RenderHudEvent;
import pl.olafcio.avoid_impl.net.screen.DrawerNative;

@Mixin(Gui.class)
public class GuiMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    @Final
    private SpectatorGui spectatorGui;

    @Inject(at = @At("TAIL"), method = "render")
    public void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (!(this.minecraft.screen instanceof LevelLoadingScreen)) {
            var event = new RenderHudEvent(
                    DrawerNative.create(guiGraphics),
                    TickTrackerNative.create(deltaTracker)
            );

            EventManager.fire(event);
        }
    }

    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;renderItemHotbar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V"), method = "renderHotbarAndDecorations", cancellable = true)
    public void renderHotbar(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        var event = new RenderHotbarEvent(
                DrawerNative.create(guiGraphics),
                TickTrackerNative.create(deltaTracker),
                1f
        );

        EventManager.fire(event);

        if (event.isCancelled())
            ci.cancel();
    }

    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/spectator/SpectatorGui;renderHotbar(Lnet/minecraft/client/gui/GuiGraphics;)V"), method = "renderHotbarAndDecorations", cancellable = true)
    public void renderHotbar__spectator(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        var event = new RenderHotbarEvent(
                DrawerNative.create(guiGraphics),
                TickTrackerNative.create(deltaTracker),
                ((ISpectatorGui) spectatorGui).avoid$getHotbarAlpha()
        );

        EventManager.fire(event);

        if (event.isCancelled())
            ci.cancel();
    }
}
