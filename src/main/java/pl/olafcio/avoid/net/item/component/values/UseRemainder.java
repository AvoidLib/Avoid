package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;
import pl.olafcio.avoid.net.item.stack.ItemStack;
import pl.olafcio.avoid_impl.net.item.stack.ItemStackNative;

public record UseRemainder(ItemStack itemstack) {
    public static final class Controller
            implements TransformingItemComponentValue<net.minecraft.world.item.component.UseRemainder, UseRemainder>
    {
        @Override
        public UseRemainder transform(net.minecraft.world.item.component.UseRemainder value) {
            return new UseRemainder(ItemStackNative.convertFrom(value.convertInto()));
        }

        @Override
        public net.minecraft.world.item.component.UseRemainder untransform(UseRemainder value) {
            return new net.minecraft.world.item.component.UseRemainder(ItemStackNative.convert(value.itemstack));
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<UseRemainder> TYPE
                  = new _value_type<>(net.minecraft.world.item.component.UseRemainder.class, new Controller());

    public static final _value_kind<UseRemainder> KIND = TYPE;
}
