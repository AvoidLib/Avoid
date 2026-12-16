package pl.olafcio.avoid_impl.mixin;

import net.minecraft.client.color.block.BlockColors;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockColors.class)
public class BlockColorsMixin {
    @Inject(at = @At("RETURN"), method = "createDefault")
    private static void createDefault(CallbackInfoReturnable<BlockColors> cir) {
        var entrypoint = cir.getReturnValue();
        var map = pl.olafcio.avoid_impl.net.block_color.BlockColors.map;

        pl.olafcio.avoid_impl.net.block_color.BlockColors.map = null;

        for (var entry : map.entrySet())
            entrypoint.register(entry.getKey(), entry.getValue());
    }
}
