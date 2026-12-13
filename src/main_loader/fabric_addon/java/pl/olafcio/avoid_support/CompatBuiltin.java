package pl.olafcio.avoid_support;

import pl.olafcio.avoid.mods.AvoidMod;
import pl.olafcio.avoid.net.placeholder.PlaceholderAPI;
import pl.olafcio.avoid.platform.AvoidWrappedLoader;

public class CompatBuiltin extends AvoidMod {
    @Override
    public void onLoad() {
        if (AvoidWrappedLoader.isModPresent("placeholder-api"))
            PlaceholderAPI.Service.setInstance(new Impl_TextPlaceholderAPI());
    }
}
