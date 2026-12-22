package pl.olafcio.avoid.annotations;

import org.jetbrains.annotations.ApiStatus;

import java.lang.annotation.*;

/**
 * Forces removal of the element for cut variants.
 */
@Documented
@Retention(RetentionPolicy.CLASS)
@Target(ElementType.METHOD)
@ApiStatus.Internal
public @interface MustCut {}
