package pl.olafcio.avoid_impl.mixin;

import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.client.event.ClientOpenToLANEvent;
import pl.olafcio.avoid_impl.net.player.gamemode.GameModeNative;

@Mixin(IntegratedServer.class)
public class IntegratedServerMixin2 {
    @Inject(at = @At("HEAD"), method = "publishServer", cancellable = true)
    public void publishServer(GameType gameType, boolean bl, int i, CallbackInfoReturnable<Boolean> cir) {
        var event = new ClientOpenToLANEvent(GameModeNative.convertFrom(gameType), bl, i);

        EventManager.fire(event);

        var force = event.getForce();
        if (force != null)
            cir.setReturnValue(force);
    }
}
