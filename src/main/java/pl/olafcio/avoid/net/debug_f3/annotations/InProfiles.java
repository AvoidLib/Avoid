package pl.olafcio.avoid.net.debug_f3.annotations;

import org.jetbrains.annotations.ApiStatus;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@ApiStatus.Internal
public @interface InProfiles {
    InProfile[] value();
}
