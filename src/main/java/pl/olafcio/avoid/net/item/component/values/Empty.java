package pl.olafcio.avoid.net.item.component.values;

import net.minecraft.util.Unit;
import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

public final class Empty {
    private static final Empty INSTANCE
                   = new Empty();

    private Empty() {}

    public static final class Controller
           implements TransformingItemComponentValue<Unit, Empty>
    {
        @Override
        public Empty transform(Unit value) {
            return INSTANCE;
        }

        @Override
        public Unit untransform(Empty value) {
            return Unit.INSTANCE;
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<Empty> TYPE
                  = new _value_type<>(Unit.class, new Controller());

    public static final _value_kind<Empty> KIND = TYPE;
}
