package pl.olafcio.avoid_loader;

import org.jetbrains.annotations.ApiStatus;

/**
 * A container of settings for the implementers of Avoid Loader.
 * <br/><br/>
 * This exists to customize Avoid Loader implementations for other platforms with services instead of patches.
 * @since v2.3
 */
@ApiStatus.Experimental
public final class AvoidLoaderSettings {
    AvoidLoaderSettings() {}

    /**
     * If {@code true}, wrap mod classloaders when they're out of the pre-stage.
     */
    public boolean wrapAfterInit = false;

    /**
     * If {@code true}, collect platform mods to be allowed as dependencies for addons.
     */
    public boolean collectPlatformDependents = true;
}
