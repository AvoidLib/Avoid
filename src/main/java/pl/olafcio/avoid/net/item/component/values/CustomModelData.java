package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

import java.util.List;

public record CustomModelData(List<Float> floats, List<Boolean> flags, List<String> strings, List<Integer> colors) {
    public static final class Controller
           implements TransformingItemComponentValue<net.minecraft.world.item.component.CustomModelData, CustomModelData>
    {
        @Override
        public CustomModelData transform(net.minecraft.world.item.component.CustomModelData value) {
            return new CustomModelData(value.floats(), value.flags(), value.strings(), value.colors());
        }

        @Override
        public net.minecraft.world.item.component.CustomModelData untransform(CustomModelData value) {
            return new net.minecraft.world.item.component.CustomModelData(value.floats, value.flags, value.strings, value.colors);
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<CustomModelData> TYPE
                  = new _value_type<>(net.minecraft.world.item.component.CustomModelData.class, new Controller());

    public static final _value_kind<CustomModelData> KIND = TYPE;
}
