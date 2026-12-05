package pl.olafcio.avoid.util;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.platform.RunningEnv;

@ApiStatus.Internal
public enum ModEnvironment {
    /**
     * Means the mod should load everywhere.
     */
    ALL,

    /**
     * Means the mod should only load on the client.
     */
    CLIENT,

    /**
     * Means the mod should only load on the dedicated server.
     */
    SERVER;

    public boolean canRunOn(RunningEnv env) {
        if (this == ALL)
            return true;
        else
            return this.name().equals(env.name());
    }
}
