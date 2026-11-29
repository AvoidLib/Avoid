package pl.olafcio.avoid_platform;

import io.papermc.paper.ServerBuildInfo;

public enum EarlyMinecraft {
    ;

    public static String getVersion() {
        return ServerBuildInfo.buildInfo().minecraftVersionId();
    }
}
