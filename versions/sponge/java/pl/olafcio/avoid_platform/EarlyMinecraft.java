package pl.olafcio.avoid_platform;

import org.spongepowered.api.Sponge;

public enum EarlyMinecraft {
    ;

    public static String getVersion() {
        return Sponge.platform().minecraftVersion().name();
    }
}
