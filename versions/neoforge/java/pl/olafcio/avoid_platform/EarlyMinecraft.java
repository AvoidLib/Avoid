package pl.olafcio.avoid_platform;

import net.neoforged.fml.loading.FMLLoader;

public enum EarlyMinecraft {
    ;

    public static String getVersion() {
        return FMLLoader.getCurrent().getVersionInfo().mcVersion();
    }
}
