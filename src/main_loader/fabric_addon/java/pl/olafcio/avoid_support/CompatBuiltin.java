package pl.olafcio.avoid_support;

import pl.olafcio.avoid.mods.AvoidMod;
import pl.olafcio.avoid.net.placeholder.PlaceholderAPI;

public class CompatBuiltin extends AvoidMod {
    @Override
    public void onLoad() {
        PlaceholderAPI.Service.setInstance(new Impl_TextPlaceholderAPI());
    }
}
