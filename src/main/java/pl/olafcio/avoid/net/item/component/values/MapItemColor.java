package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

public record MapItemColor(int rgb) {
    public static final class Controller
            implements TransformingItemComponentValue<net.minecraft.world.item.component.MapItemColor, MapItemColor>
    {
        @Override
        public MapItemColor transform(net.minecraft.world.item.component.MapItemColor value) {
            return new MapItemColor(value.rgb());
        }

        @Override
        public net.minecraft.world.item.component.MapItemColor untransform(MapItemColor value) {
            return new net.minecraft.world.item.component.MapItemColor(value.rgb);
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<MapItemColor> TYPE
                  = new _value_type<>(net.minecraft.world.item.component.MapItemColor.class, new Controller());

    public static final _value_kind<MapItemColor> KIND = TYPE;
}
