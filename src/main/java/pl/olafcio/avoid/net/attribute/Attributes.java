package pl.olafcio.avoid.net.attribute;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.id.Identification;

import java.lang.reflect.AnnotatedElement;

/**
 * A namespace for managing attributes.
 */
@ApiStatus.Experimental
public final class Attributes {
    private Attributes() {}

    /**
     * Registers an attribute.
     */
    public static void register(Identification id, Class<? extends Attribute> attribute) {
        pl.olafcio.avoid_impl.net.attribute.Attributes.register(id, attribute, attribute);
    }

    /**
     * Registers an attribute with the provided {@linkplain AttributeBuilder annotation configuration}.
     */
    public static void register(Identification id, Class<? extends Attribute> attribute, AnnotatedElement config) {
        pl.olafcio.avoid_impl.net.attribute.Attributes.register(id, attribute, config);
    }
}
