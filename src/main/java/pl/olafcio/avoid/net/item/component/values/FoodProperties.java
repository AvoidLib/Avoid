package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

public record FoodProperties(int nutrition, float saturation, boolean canAlwaysEat) {
    public static final class Controller
           implements TransformingItemComponentValue<net.minecraft.world.food.FoodProperties, FoodProperties>
    {
        @Override
        public FoodProperties transform(net.minecraft.world.food.FoodProperties value) {
            return new FoodProperties(value.nutrition(), value.saturation(), value.canAlwaysEat());
        }

        @Override
        public net.minecraft.world.food.FoodProperties untransform(FoodProperties value) {
            return new net.minecraft.world.food.FoodProperties(value.nutrition, value.saturation, value.canAlwaysEat);
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<FoodProperties> TYPE
                  = new _value_type<>(net.minecraft.world.food.FoodProperties.class, new Controller());

    public static final _value_kind<FoodProperties> KIND = TYPE;
}
