package pl.olafcio.avoid_platform;

import pl.olafcio.avoid_loader.interfaces.services.IModLoader;
import pl.olafcio.avoid_loader.interfaces.IMod;
import pl.olafcio.avoid_loader.interfaces.IModFile;
import pl.olafcio.avoid_loader.AvoidLoader;

import java.util.Collection;
import java.util.List;

public final class SpongeSettingsCustomizer implements IModLoader {
    @Override
    public void load() {
        AvoidLoader.getSettings().collectPlatformDependents = false;
    }

    @Override
    public Collection<IMod> process(IModFile modFile) {
        // no-op
        return List.of();
    }
}
