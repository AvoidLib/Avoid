package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

public record Enchantable(int value) {
    public static final class Controller
            implements TransformingItemComponentValue<net.minecraft.world.item.enchantment.Enchantable, Enchantable>
    {
        @Override
        public Enchantable transform(net.minecraft.world.item.enchantment.Enchantable value) {
            return new Enchantable(value.value());
        }

        @Override
        public net.minecraft.world.item.enchantment.Enchantable untransform(Enchantable value) {
            return new net.minecraft.world.item.enchantment.Enchantable(value.value);
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<Enchantable> TYPE
                  = new _value_type<>(net.minecraft.world.item.enchantment.Enchantable.class, new Controller());

    public static final _value_kind<Enchantable> KIND = TYPE;
}
