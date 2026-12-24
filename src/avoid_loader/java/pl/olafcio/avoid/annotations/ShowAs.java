package pl.olafcio.avoid.annotations;

import org.intellij.lang.annotations.MagicConstant;
import org.jetbrains.annotations.ApiStatus;

import java.lang.annotation.*;

/**
 * Changes the visibility of the element for cut variants.
 */
@Documented
@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.FIELD, ElementType.METHOD, ElementType.CONSTRUCTOR })
@ApiStatus.Internal
public @interface ShowAs {
    @MagicConstant(stringValues = {"protected", "private"})
    String value();
}
