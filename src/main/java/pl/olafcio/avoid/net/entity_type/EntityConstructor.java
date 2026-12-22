package pl.olafcio.avoid.net.entity_type;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.entity.Entity;

/**
 * @param <T> The entity class to construct.
 */
@FunctionalInterface
@ApiStatus.Experimental
public interface EntityConstructor<T extends Entity> {
    T construct(int id, Object... args);
}
