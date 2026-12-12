package pl.olafcio.avoid.mods.events_loader;

import pl.olafcio.avoid.mods.AvoidModMeta;
import pl.olafcio.avoid_loader.interfaces.IMod;

/**
 * Fired when a mod is being enabled.
 */
public record ModEnablingEvent(AvoidModMeta meta, IMod mod) {
    @Deprecated(since = "v2.3")
    public ModEnablingEvent(AvoidModMeta meta) {
        this(meta, null);
    }
}
