package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.font.GlyphInfo;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pl.olafcio.avoid_impl.mixininterface.IStyle;

@Mixin(Font.PreparedTextBuilder.class)
public class FontMixin {
    @WrapOperation(at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/font/GlyphInfo;getShadowOffset()F"), method = "accept(ILnet/minecraft/network/chat/Style;Lnet/minecraft/client/gui/font/glyphs/BakedGlyph;)Z")
    public float accept(GlyphInfo instance, Operation<Float> original, @Local(argsOnly = true) Style style) {
        var override = ((IStyle) (Object) style).avoid$shadowoffset();
        if (override != null)
            return override;

        return original.call(instance);
    }
}
