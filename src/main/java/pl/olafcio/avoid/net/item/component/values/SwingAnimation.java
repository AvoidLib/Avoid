package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

public record SwingAnimation(SwingAnimationType type, int duration) {
    public static final SwingAnimation DEFAULT
                  = new SwingAnimation(SwingAnimationType.WHACK, 6);

    public static final class Controller
            implements TransformingItemComponentValue<net.minecraft.world.item.component.SwingAnimation, SwingAnimation>
    {
        @Override
        public SwingAnimation transform(net.minecraft.world.item.component.SwingAnimation value) {
            return new SwingAnimation(SwingAnimationType.REV_LOOKUP.get(value.type()), value.duration());
        }

        @Override
        public net.minecraft.world.item.component.SwingAnimation untransform(SwingAnimation value) {
            return new net.minecraft.world.item.component.SwingAnimation(SwingAnimationType.LOOKUP.get(value.type), value.duration);
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<SwingAnimation> TYPE
                  = new _value_type<>(net.minecraft.world.item.component.SwingAnimation.class, new Controller());

    public static final _value_kind<SwingAnimation> KIND = TYPE;
}
