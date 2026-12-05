package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

public enum MapPostProcessing {
    LOCK(0),
    SCALE(1);

    private final int index;

    MapPostProcessing(int index) {
        this.index = index;
    }

    public int getIndex() {
        return index;
    }

    public static final class Controller
           implements TransformingItemComponentValue<net.minecraft.world.item.component.MapPostProcessing, MapPostProcessing>
    {
        @Override
        public MapPostProcessing transform(net.minecraft.world.item.component.MapPostProcessing value) {
            return MapPostProcessing.values()[value.ordinal()];
        }

        @Override
        public net.minecraft.world.item.component.MapPostProcessing untransform(MapPostProcessing value) {
            return net.minecraft.world.item.component.MapPostProcessing.values()[value.ordinal()];
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<MapPostProcessing> TYPE
                  = new _value_type<>(null, net.minecraft.world.item.component.MapPostProcessing.STREAM_CODEC, new Controller());

    public static final _value_kind<MapPostProcessing> KIND = TYPE;
}
