package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.entity.layers.Deadmau5EarsLayer;
import net.minecraft.client.renderer.entity.state.PlayerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pl.olafcio.avoid_impl.mixininterface.IPlayerRenderState;

@Mixin(Deadmau5EarsLayer.class)
public class Deadmau5EarsLayerMixin {
    @WrapOperation(at = @At(value = "INVOKE", target = "Ljava/lang/String;equals(Ljava/lang/Object;)Z"), method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/PlayerRenderState;FF)V")
    public boolean render__isDeadmau5(String instance, Object name, Operation<Boolean> original, @Local(argsOnly = true) PlayerRenderState playerRenderState) {
        var val = ((IPlayerRenderState) playerRenderState).avoid$deadmau5();
        if (val != null)
            return val;

        return original.call(instance, name);
    }
}
