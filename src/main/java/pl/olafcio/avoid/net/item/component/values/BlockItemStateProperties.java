package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

import java.util.Map;

public record BlockItemStateProperties(Map<String, String> properties) {
    public static final class Controller
                        implements TransformingItemComponentValue<net.minecraft.world.item.component.BlockItemStateProperties, BlockItemStateProperties>
    {
        @Override
        public BlockItemStateProperties transform(net.minecraft.world.item.component.BlockItemStateProperties value) {
            return new BlockItemStateProperties(value.properties());
        }

        @Override
        public net.minecraft.world.item.component.BlockItemStateProperties untransform(BlockItemStateProperties value) {
            return new net.minecraft.world.item.component.BlockItemStateProperties(value.properties);
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<BlockItemStateProperties> TYPE
                  = new _value_type<>(net.minecraft.world.item.component.BlockItemStateProperties.class, new Controller());

    public static final _value_kind<BlockItemStateProperties> KIND = TYPE;
}
