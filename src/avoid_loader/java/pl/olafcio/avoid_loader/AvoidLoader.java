package pl.olafcio.avoid_loader;

import org.jetbrains.annotations.ApiStatus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@ApiStatus.Experimental
public final class AvoidLoader {
    private static final String BRAND = "MetaAvoid";
    private static final String VERSION;
    private static final AvoidLoaderSettings SETTINGS = new AvoidLoaderSettings();

    public static String getBrand() {
        return BRAND;
    }
    public static String getVersion() {
        return VERSION;
    }
    public static AvoidLoaderSettings getSettings() {
        return SETTINGS;
    }

    static {
        try (var stream = AvoidLoader.class.getResourceAsStream("/.version")) {
            VERSION = new String(stream.readAllBytes(), StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            throw new RuntimeException("AvoidLib failed to get its version", e);
        }
    }

    private AvoidLoader() {}
}
