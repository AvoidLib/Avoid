package pl.olafcio.avoid_platform;

import net.minecraftforge.fml.loading.FMLLoader;

public enum EarlyMinecraft {
    ;

    public static String getVersion() {
        return FMLLoader.versionInfo().mcVersion();
    }
}
