package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

public record MapId(int id) {
    public static final class Controller
            implements TransformingItemComponentValue<net.minecraft.world.level.saveddata.maps.MapId, MapId>
    {
        @Override
        public MapId transform(net.minecraft.world.level.saveddata.maps.MapId value) {
            return new MapId(value.id());
        }

        @Override
        public net.minecraft.world.level.saveddata.maps.MapId untransform(MapId value) {
            return new net.minecraft.world.level.saveddata.maps.MapId(value.id);
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<MapId> TYPE
                  = new _value_type<>(net.minecraft.world.level.saveddata.maps.MapId.class, new Controller());

    public static final _value_kind<MapId> KIND = TYPE;
}
