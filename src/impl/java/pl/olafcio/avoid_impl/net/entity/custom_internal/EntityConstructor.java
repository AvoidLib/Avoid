package pl.olafcio.avoid_impl.net.entity.custom_internal;

import pl.olafcio.avoid.net.entity.Entity;

/**
 * @deprecated Use {@link pl.olafcio.avoid.net.entity_type.EntityConstructor} instead.
 * @param <T> The entity class to construct.
 */
@FunctionalInterface
@Deprecated(forRemoval = true, since = "v2.4")
public interface EntityConstructor<T extends Entity> {
    T construct(int id, Object... args);
}
