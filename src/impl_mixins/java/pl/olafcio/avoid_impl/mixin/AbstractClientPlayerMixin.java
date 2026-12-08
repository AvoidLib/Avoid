package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import net.minecraft.client.entity.ClientAvatarState;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.client.event.ClientFovEvent;
import pl.olafcio.avoid.net.player.PlayerNative;
import pl.olafcio.avoid.net.player_client.event.ClientPlayerBobEvent;
import pl.olafcio.avoid_impl.mixininterface.IAbstractClientPlayer;

@Mixin(AbstractClientPlayer.class)
public class AbstractClientPlayerMixin implements IAbstractClientPlayer {
    @Inject(at = @At("TAIL"), method = "getFieldOfViewModifier")
    public void getFieldOfViewModifier(
            boolean bl,
            float __,
            CallbackInfoReturnable<Float> cir,
            @Local(ordinal = 1) LocalFloatRef g,
            @Local(ordinal = 0, argsOnly = true) LocalFloatRef f
    ) {
        var event = new ClientFovEvent(f.get(), g.get());

        EventManager.fire(event);

        f.set(event.fovInOptions());
        g.set(event.scale());
    }

    //#region updatebob
    @WrapOperation(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/entity/ClientAvatarState;updateBob(F)V"), method = "updateBob")
    private void updateBob__updateBob(ClientAvatarState instance, float f, Operation<Void> original) {
        var event = new ClientPlayerBobEvent(
                PlayerNative.convertFrom((Player) (Object) this),
                f
        );

        EventManager.fire(event);

        original.call(instance, event.getBob());
    }
    //#regionEnd updatebob

    @Shadow@Final@Mutable private boolean showExtraEars;

    @Override
    public void avoidlib$setDeadmauEars(boolean value) {
        this.showExtraEars = value;
    }
}
