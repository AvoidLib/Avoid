package pl.olafcio.avoid.net.entity_type;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.annotations.MustCut;
import pl.olafcio.avoid.net.id.Identification;

@ApiStatus.Experimental
public final class EntityTypes {
    @ApiStatus.Internal
    private EntityTypes() {}

    /**
     * <b>NOTE:</b> Creating entity types on Paper may not work.
     */
    public static <T extends pl.olafcio.avoid.net.entity.Entity> void register(Identification entityTypeID, Class<? extends T> klass, EntityConstructor<T> constructor) {
        pl.olafcio.avoid_impl.net.entity_type.EntityTypes.register(entityTypeID, klass, constructor);
    }

    /**
     * @deprecated Use {@link EntityConstructor net.entity_type.EntityConstructor} instead of the one in impl.
     */
    @Deprecated(forRemoval = true, since = "v2.4")
    @MustCut
    public static <T extends pl.olafcio.avoid.net.entity.Entity> void register(Identification entityTypeID, Class<? extends T> klass, pl.olafcio.avoid_impl.net.entity.custom_internal.EntityConstructor<T> constructor) {
        pl.olafcio.avoid_impl.net.entity_type.EntityTypes.register(entityTypeID, klass, constructor::construct);
    }
}
