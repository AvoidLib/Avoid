package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

public record OminousBottleAmplifier(int level) {
    public static final class Controller
           implements TransformingItemComponentValue<net.minecraft.world.item.component.OminousBottleAmplifier, OminousBottleAmplifier>
    {
        @Override
        public OminousBottleAmplifier transform(net.minecraft.world.item.component.OminousBottleAmplifier value) {
            return new OminousBottleAmplifier(value.value());
        }

        @Override
        public net.minecraft.world.item.component.OminousBottleAmplifier untransform(OminousBottleAmplifier value) {
            return new net.minecraft.world.item.component.OminousBottleAmplifier(value.level);
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<OminousBottleAmplifier> TYPE
                  = new _value_type<>(net.minecraft.world.item.component.OminousBottleAmplifier.class, new Controller());

    public static final _value_kind<OminousBottleAmplifier> KIND = TYPE;
}
