package pl.olafcio.avoid_platform.loader_impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.olafcio.avoid_loader.AvoidLoader;
import pl.olafcio.avoid_loader.PreModLoader;
import pl.olafcio.avoid_loader.interfaces.services.IModProcessor;
import pl.olafcio.avoid_loader.versioning.VersionMatcher;
import pl.olafcio.avoid_loader.interfaces.IMod;
import pl.olafcio.avoid_loader.interfaces.standard.IAvoidModMetadata;

public final class AvoidModDependencyChecker implements IModProcessor {
    public static final VersionMatcher matcher
                  = new VersionMatcher();

    private static final Logger LOGGER
                       = LoggerFactory.getLogger("Avoid Loader/Dependency Checker");

    @Override
    public void process(IMod mod) {
        if (mod.metadata() instanceof IAvoidModMetadata meta)
        {
            iter:
            for (var entry : meta.dependencies().entrySet()) {
                if (entry.getKey().equals("avoid")) {
                    if (!matcher.matches(entry.getValue(), AvoidLoader.getVersion())) {
                        throw new RuntimeException("Addon '%s' requires version %s of '%s', but you have '%s'".formatted(meta.id(), entry.getValue(), entry.getKey(), AvoidLoader.getVersion()));
                    }

                    LOGGER.debug("Addon 'avoid' matches notation '%s'  (required by %s)".formatted(entry.getValue(), meta.id()));
                } else {
                    for (var mod2 : PreModLoader.getMods()) {
                        var meta2 = mod2.metadata();
                        if (meta2 != null && meta2.id().equals(entry.getKey())) {
                            // Dependency present™

                            if (!matcher.matches(entry.getValue(), meta2.version())) {
                                throw new RuntimeException("Addon '%s' requires version %s of '%s', but you have '%s'".formatted(meta.id(), entry.getValue(), entry.getKey(), meta2.version()));
                            }

                            LOGGER.debug("Addon '%s' matches notation '%s'  (required by %s)".formatted(meta2.id(), entry.getValue(), meta.id()));

                            continue iter;
                        }
                    }

                    throw new RuntimeException("Addon '%s' requires '%s' (version '%s'), which is not installed".formatted(meta.id(), entry.getKey(), entry.getValue()));
                }
            }
        }
    }
}
