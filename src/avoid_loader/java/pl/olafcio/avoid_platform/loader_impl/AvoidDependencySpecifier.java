package pl.olafcio.avoid_platform.loader_impl;

import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid_loader.AvoidLoader;
import pl.olafcio.avoid_loader.interfaces.services.standard.IAvoidModDependencySpecifier;

public final class AvoidDependencySpecifier implements IAvoidModDependencySpecifier {
    @Override
    @Nullable
    public String specifyVersion(String dependency) {
        if (dependency.equals("avoid"))
            return AvoidLoader.getVersion();

        return null;
    }
}
