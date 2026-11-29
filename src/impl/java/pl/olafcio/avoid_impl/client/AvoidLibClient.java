package pl.olafcio.avoid_impl.client;

import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.client.options.Options;

public class AvoidLibClient {
    @ApiStatus.Internal
    public static Minecraft mc;

    public static void onInitializeClient() {
        Options.clinit();
    }
}
