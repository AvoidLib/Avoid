package pl.olafcio.avoid_impl.net.client.options;

import net.minecraft.client.Options;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import pl.olafcio.avoid.annotations.Native;
import pl.olafcio.avoid.annotations.dist.MCEnvironment;
import pl.olafcio.avoid.net.client.options.Option;
import pl.olafcio.avoid_impl.client.AvoidLibClient;

@Native
@NullMarked
@MCEnvironment("client")
@ApiStatus.Internal
public final class OptionsNative {
    @ApiStatus.Internal
    private OptionsNative() {}

    public static Option<Boolean> advancedItemTooltips() {
        return new FieldOption<>(
                opt -> opt.advancedItemTooltips,
                val -> AvoidLibClient.mc.options.advancedItemTooltips = val
        );
    }

    public static Option<Boolean> hideHUD() {
        return new FieldOption<>(
                opt -> opt.hideGui,
                val -> AvoidLibClient.mc.options.hideGui = val
        );
    }

    public static Option<Boolean> hideServerAddress() {
        return new FieldOption<>(
                opt -> opt.hideServerAddress,
                val -> AvoidLibClient.mc.options.hideServerAddress = val
        );
    }

    public static Option<Boolean> joinedFirstServer() {
        return new FieldOption<>(
                opt -> opt.joinedFirstServer,
                val -> AvoidLibClient.mc.options.joinedFirstServer = val
        );
    }

    public static Option<Boolean> onboardAccessibility() {
        return new FieldOption<>(
                opt -> opt.onboardAccessibility,
                val -> AvoidLibClient.mc.options.onboardAccessibility = val
        );
    }

    public static Option<Boolean> pauseOnLostFocus() {
        return new FieldOption<>(
                opt -> opt.pauseOnLostFocus,
                val -> AvoidLibClient.mc.options.pauseOnLostFocus = val
        );
    }

    public static Option<Boolean> skipMultiplayerWarning() {
        return new FieldOption<>(
                opt -> opt.skipMultiplayerWarning,
                val -> AvoidLibClient.mc.options.skipMultiplayerWarning = val
        );
    }

    public static Option<Boolean> smoothCamera() {
        return new FieldOption<>(
                opt -> opt.smoothCamera,
                val -> AvoidLibClient.mc.options.smoothCamera = val
        );
    }

    public static Option<Integer> glDebugVerbosity() {
        return new FieldOption<>(
                opt -> opt.glDebugVerbosity,
                val -> AvoidLibClient.mc.options.glDebugVerbosity = val
        );
    }

    public static Option<String> language() {
        return new FieldOption<>(
                opt -> opt.languageCode,
                val -> AvoidLibClient.mc.options.languageCode = val
        );
    }

    public static Option<Boolean> useNativeTransport() {
        return new FieldOption<>(
                Options::useNativeTransport,
                val -> AvoidLibClient.mc.options.useNativeTransport = val
        );
    }
}
