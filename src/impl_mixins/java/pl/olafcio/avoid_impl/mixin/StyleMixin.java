package pl.olafcio.avoid_impl.mixin;

import net.minecraft.network.chat.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import pl.olafcio.avoid_impl.mixininterface.IStyle;

@Mixin(Style.class)
public class StyleMixin implements IStyle {
    @Unique
    public Float shadowoffset;

    @Override
    public Float avoid$shadowoffset() {
        return shadowoffset;
    }

    @Override
    public void avoid$shadowoffset(Float value) {
        shadowoffset = value;
    }
}
