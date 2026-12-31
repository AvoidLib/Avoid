package pl.olafcio.avoid.net.attribute.properties;

import java.lang.annotation.*;

/**
 * Defines the default value of the attribute.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface _defaultValue {
    double value();
}
