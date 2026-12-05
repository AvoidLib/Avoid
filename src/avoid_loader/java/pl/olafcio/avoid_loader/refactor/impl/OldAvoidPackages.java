package pl.olafcio.avoid_loader.refactor.impl;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid_loader.refactor.IRefactor;

/**
 * Fixes Avoid &lt;v1.28 addons.
 */
@ApiStatus.Internal
public final class OldAvoidPackages implements IRefactor {
    @Override
    public String convert(String name) {
        if (name.startsWith("pl.olafcio.avoid.Avoid"))
            name = "pl.olafcio.avoid.api.Avoid" + name.substring(22);
        else if (name.startsWith("pl.olafcio.avoid.RunningEnv"))
            name = "pl.olafcio.avoid.platform.RunningEnv" + name.substring(27);
        else if (name.startsWith("pl.olafcio.avoid.AvoidWrappedLoader"))
            name = "pl.olafcio.avoid.platform.AvoidWrappedLoader" + name.substring(35);
        else if (name.startsWith("pl.olafcio.avoid.platform.Platform"))
            name = "pl.olafcio.avoid.platform.mod.Platform" + name.substring(34);
        else if (name.startsWith("pl.olafcio.avoid.NotImplementedException"))
            name = "pl.olafcio.avoid.errors.NotImplementedException" + name.substring(40);
        else if (name.startsWith("pl.olafcio.avoid.ImproperEnvironment"))
            name = "pl.olafcio.avoid.errors.ImproperEnvironment" + name.substring(36);
        else if (name.startsWith("pl.olafcio.avoid.mods.ModEnvironment"))
            name = "pl.olafcio.avoid.util.ModEnvironment" + name.substring(36);
        else if (name.startsWith("pl.olafcio.avoid.AvoidManager"))
            name = "pl.olafcio.avoid.mods.loader.AvoidModLoader" + name.substring(29);

        return name;
    }

    @Override
    public String convertBytecode(String name) {
        name = name.replace("pl.olafcio.avoid.Avoid", "pl.olafcio.avoid.api.Avoid");
        name = name.replace("pl.olafcio.avoid.RunningEnv", "pl.olafcio.avoid.platform.RunningEnv");
        name = name.replace("pl.olafcio.avoid.AvoidWrappedLoader", "pl.olafcio.avoid.platform.AvoidWrappedLoader");
        name = name.replace("pl.olafcio.avoid.platform.Platform", "pl.olafcio.avoid.platform.mod.Platform");
        name = name.replace("pl.olafcio.avoid.NotImplementedException", "pl.olafcio.avoid.errors.NotImplementedException");
        name = name.replace("pl.olafcio.avoid.ImproperEnvironment", "pl.olafcio.avoid.errors.ImproperEnvironment");
        name = name.replace("pl.olafcio.avoid.mods.ModEnvironment", "pl.olafcio.avoid.util.ModEnvironment");
        name = name.replace("pl.olafcio.avoid.AvoidManager", "pl.olafcio.avoid.mods.loader.AvoidModLoader");

        name = name.replace("pl/olafcio/avoid/Avoid", "pl/olafcio/avoid/api/Avoid");
        name = name.replace("pl/olafcio/avoid/RunningEnv", "pl/olafcio/avoid/platform/RunningEnv");
        name = name.replace("pl/olafcio/avoid/AvoidWrappedLoader", "pl/olafcio/avoid/platform/AvoidWrappedLoader");
        name = name.replace("pl/olafcio/avoid/platform/Platform", "pl/olafcio/avoid/platform/mod/Platform");
        name = name.replace("pl/olafcio/avoid/NotImplementedException", "pl/olafcio/avoid/errors/NotImplementedException");
        name = name.replace("pl/olafcio/avoid/ImproperEnvironment", "pl/olafcio/avoid/errors/ImproperEnvironment");
        name = name.replace("pl/olafcio/avoid/mods/ModEnvironment", "pl/olafcio/avoid/util/ModEnvironment");
        name = name.replace("pl/olafcio/avoid/AvoidManager", "pl/olafcio/avoid/mods/loader/AvoidModLoader");

        return name;
    }
}
