package pl.olafcio.avoid.net.attribute.properties;

import java.lang.annotation.*;

/**
 * Specifies the minimum and maximum values for the attribute.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface _ranged {
    double min();
    double max();
}
