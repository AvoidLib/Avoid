package pl.olafcio.avoid_impl.client;

import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.ApiStatus;

import java.util.HashMap;

public class AvoidLibClient {
    @ApiStatus.Internal
    public static Minecraft mc;

    public static void onInitializeClient() {
    }
}
