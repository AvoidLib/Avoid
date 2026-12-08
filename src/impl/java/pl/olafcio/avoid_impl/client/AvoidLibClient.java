package pl.olafcio.avoid_impl.client;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.client.options.Options;

import java.util.HashMap;

public class AvoidLibClient {
    @ApiStatus.Internal
    public static Minecraft mc;

    public static void onInitializeClient() {
        var all = new HashMap<>(KeyMapping.ALL);
        var map = new HashMap<>(KeyMapping.MAP);

        Options.clinit();

        KeyMapping.ALL = all;
        KeyMapping.MAP = map;
    }
}
