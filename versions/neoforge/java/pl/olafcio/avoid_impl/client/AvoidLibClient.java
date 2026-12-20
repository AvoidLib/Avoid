package pl.olafcio.avoid_impl.client;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.client.settings.KeyMappingLookup;
import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.client.options.Options;
import pl.olafcio.reflectstorm.ReflectStorm;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class AvoidLibClient {
    @ApiStatus.Internal
    public static Minecraft mc;

    private static final ReflectStorm.Field KeyMapping_map
                       = ReflectStorm.builder()
                                     .klass(KeyMapping.class)
                                     .field("MAP", KeyMappingLookup.class);

    private static final ReflectStorm.Field KeyMappingLookup_map
                       = ReflectStorm.builder()
                                     .klass(KeyMappingLookup.class)
                                     .field("map", EnumMap.class);

    public static void onInitializeClient() {
        var all = new HashMap<>(KeyMapping.ALL);
        var lookup = KeyMapping_map.get(null);
        var map = new EnumMap((Map<?, ?>) KeyMappingLookup_map.get(lookup));

        Options.clinit();

        KeyMapping.ALL = all;
        KeyMappingLookup_map.set(lookup, map);
    }
}
