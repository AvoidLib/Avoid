package pl.olafcio.avoid_platform.loader_impl;

import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid_loader.interfaces.services.standard.IAvoidModDependencySpecifier;
import pl.olafcio.avoid_platform.EarlyMinecraft;

public final class MinecraftDependencySpecifier implements IAvoidModDependencySpecifier {
    @Override
    @Nullable
    public String specifyVersion(String dependency) {
        if (dependency.equals("minecraft"))
            return EarlyMinecraft.getVersion();

        return null;
    }
}
