package pl.olafcio.avoid_platform.loader_impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.olafcio.avoid_loader.PreModLoader;
import pl.olafcio.avoid_loader.interfaces.services.IModProcessor;
import pl.olafcio.avoid_loader.interfaces.services.standard.IAvoidModDependencySpecifier;
import pl.olafcio.avoid_loader.versioning.VersionMatcher;
import pl.olafcio.avoid_loader.interfaces.IMod;
import pl.olafcio.avoid_loader.interfaces.standard.IAvoidModMetadata;

import java.util.Collection;

public final class AvoidModDependencyChecker implements IModProcessor {
    public static final VersionMatcher matcher
                  = new VersionMatcher();

    private static final Logger LOGGER
                       = LoggerFactory.getLogger("Avoid Loader/Dependency Checker");

    private final Collection<IAvoidModDependencySpecifier> specifiers
                = PreModLoader.getInstance().loadService(IAvoidModDependencySpecifier.class);

    @Override
    public void process(IMod mod) {
        if (mod.metadata() instanceof IAvoidModMetadata meta)
        {
            for (var entry : meta.dependencies().entrySet()) {
                String version;

                search:
                {
                    for (var specifier : specifiers) {
                        var version2 = specifier.specifyVersion(entry.getKey());
                        if (version2 != null) {
                            version = version2;
                            break search;
                        }
                    }

                    throw new RuntimeException("Addon '%s' requires '%s' (version '%s'), which is not installed".formatted(meta.id(), entry.getKey(), entry.getValue()));
                }

                if (!matcher.matches(entry.getValue(), version)) {
                    throw new RuntimeException("Addon '%s' requires version %s of '%s', but you have '%s'".formatted(meta.id(), entry.getValue(), entry.getKey(), version));
                }

                LOGGER.debug("Addon '%s' matches notation '%s'  (required by %s)".formatted(entry.getKey(), entry.getValue(), meta.id()));
            }
        }
    }
}
