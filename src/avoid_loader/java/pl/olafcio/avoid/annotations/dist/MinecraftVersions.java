package pl.olafcio.avoid.annotations.dist;

import org.jetbrains.annotations.ApiStatus;

import java.lang.annotation.*;

/**
 * @see MinecraftVersion
 */
@ApiStatus.Internal
@Target({ ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD })
@Retention(RetentionPolicy.CLASS)
@Documented
public @interface MinecraftVersions {
    MinecraftVersion[] value();
}
