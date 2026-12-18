package re.avoidmc.mcenvironment;

import pl.olafcio.avoid.mods.AvoidMod;
import pl.olafcio.avoid_loader.PreModLoader;

public class MCEnvironmentAddon extends AvoidMod {
    @Override
    public void onEnable() {
        getLogger().info("Enabling AvoidMCEnvironment [builtin]");

        try {
            PreModLoader.addTransformer(new MCEnvironmentTransformer());
        } catch (Exception e) {
            getLogger().warn("@MCEnvironment unsupported");
        }
    }
}
