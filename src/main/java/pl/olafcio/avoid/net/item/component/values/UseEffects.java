package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

public record UseEffects(boolean canSprint, boolean interactVibrations, float speedMultiplier) {
    public static final class Controller
           implements TransformingItemComponentValue<net.minecraft.world.item.component.UseEffects, UseEffects>
    {
        @Override
        public UseEffects transform(net.minecraft.world.item.component.UseEffects value) {
            return new UseEffects(value.canSprint(), value.interactVibrations(), value.speedMultiplier());
        }

        @Override
        public net.minecraft.world.item.component.UseEffects untransform(UseEffects value) {
            return new net.minecraft.world.item.component.UseEffects(value.canSprint, value.interactVibrations, value.speedMultiplier);
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<UseEffects> TYPE
                  = new _value_type<>(net.minecraft.world.item.component.UseEffects.class, new Controller());

    public static final _value_kind<UseEffects> KIND = TYPE;
}
