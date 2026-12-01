package pl.olafcio.avoid_platform;

import net.fabricmc.loader.api.FabricLoader;

public enum EarlyMinecraft {
    ;

    public static String getVersion() {
        return FabricLoader.getInstance().getRawGameVersion();
    }
}
