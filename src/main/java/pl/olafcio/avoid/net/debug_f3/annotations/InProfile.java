package pl.olafcio.avoid.net.debug_f3.annotations;

import org.intellij.lang.annotations.MagicConstant;

import java.lang.annotation.*;

/**
 * Annotates the default status for an {@linkplain pl.olafcio.avoid.net.debug_f3.panel.ElementGroup element group} on the specified profile.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Repeatable(InProfiles.class)
public @interface InProfile {
    /**
     * The profile to set the status of the element group in.
     */
    @MagicConstant(stringValues = {"default", "performance"})
    String value();

    /**
     * The status of the element group to set.
     */
    @MagicConstant(stringValues = {"always_on", "in_overlay"})
    String status() default "in_overlay";

    /**
     * Whether to fail when the profile doesn't exist.
     */
    boolean fail() default true;
}
