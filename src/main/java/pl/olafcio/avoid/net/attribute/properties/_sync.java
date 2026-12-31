package pl.olafcio.avoid.net.attribute.properties;

import java.lang.annotation.*;

/**
 * Makes the attribute synchronized across network.<br/>
 * In other words, makes players aware of its value.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface _sync {}
