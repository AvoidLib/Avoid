package pl.olafcio.avoid_impl.mixin;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.entity.state.PlayerRenderState;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.olafcio.avoid_impl.mixininterface.IAbstractClientPlayer;
import pl.olafcio.avoid_impl.mixininterface.IPlayerRenderState;

@Mixin(PlayerRenderer.class)
public class PlayerRendererMixin {
    @Inject(
            at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/entity/state/PlayerRenderState;leftArmPose:Lnet/minecraft/client/model/HumanoidModel$ArmPose;", opcode = Opcodes.PUTFIELD),
            method = "extractRenderState(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/client/renderer/entity/state/PlayerRenderState;F)V"
    )
    public void extractRenderState(AbstractClientPlayer abstractClientPlayer, PlayerRenderState playerRenderState, float f, CallbackInfo ci) {
        var val = ((IAbstractClientPlayer) abstractClientPlayer).avoidlib$showExtraEars();
        if (val != null)
            ((IPlayerRenderState) playerRenderState).avoid$deadmau5(val);
    }
}
