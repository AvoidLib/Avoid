package pl.olafcio.avoid_platform.loader_impl;

import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid_loader.PreModLoader;
import pl.olafcio.avoid_loader.interfaces.services.standard.IAvoidModDependencySpecifier;

public final class AvoidModDependencySpecifier implements IAvoidModDependencySpecifier {
    @Override
    public @Nullable String specifyVersion(String dependency) {
        var mods = PreModLoader.getMods();

        for (var mod : mods) {
            var meta2 = mod.metadata();
            if (meta2 != null && meta2.id().equals(dependency)) {
                return meta2.version();
            }
        }

        return null;
    }
}
