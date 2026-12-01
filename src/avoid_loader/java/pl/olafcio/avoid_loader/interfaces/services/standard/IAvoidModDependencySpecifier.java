package pl.olafcio.avoid_loader.interfaces.services.standard;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

/**
 * Finds versions of dependencies.
 * <br/><br/>
 * This is useful when mods may want to depend on something,<br>
 * that is not an Avoid mod - for example <b>Minecraft</b>.
 * @see IAvoidModDescriber
 * @service
 */
@ApiStatus.Experimental
public interface IAvoidModDependencySpecifier {
    /**
     * Returns the version of a dependency under the given ID, if this specifier recognizes it.<br/>
     * Otherwise, should return {@code null}.
     * @param dependency The ID of the dependency to resolve the version of.
     * @return The resolved version of the given dependency.
     */
    @Nullable
    String specifyVersion(String dependency);
}
