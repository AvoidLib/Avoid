package pl.olafcio.avoid.net.attribute.properties;

import pl.olafcio.avoid.net.attribute.values.Category;

import java.lang.annotation.*;

/**
 * Specifies the category of the attribute.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface _category {
    Category value();
}
