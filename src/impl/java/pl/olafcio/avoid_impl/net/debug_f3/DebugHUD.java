package pl.olafcio.avoid_impl.net.debug_f3;

import net.minecraft.client.gui.components.debug.DebugEntryCategory;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import pl.olafcio.avoid.net.debug_f3.DebugCategory;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid_impl.net.chat.converter.COFromNative;
import pl.olafcio.avoid_impl.net.chat.converter.COToNative;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.util.HashMap;
import java.util.LinkedHashMap;

public final class DebugHUD {
    private DebugHUD() {}

    public static final LinkedHashMap<Identification, Panel> map
                  = new LinkedHashMap<>();

    public static final HashMap<Identification, AvoidDebugCategory> categories
                  = new HashMap<>() {{
                        put(Identification.of("minecraft:screen_text"), convert(DebugEntryCategory.SCREEN_TEXT));
                        put(Identification.of("minecraft:renderer"), convert(DebugEntryCategory.RENDERER));
                  }};

    private static AvoidDebugCategory convert(DebugEntryCategory mc) {
        return new AvoidDebugCategory(new DebugCategory(COFromNative.from(mc.label()), mc.sortKey()), mc);
    }

    public static void addPanel(Identification id, Panel panel) {
        map.put(id, panel);

        var idnt = IdentificationNative.convert(id);

        for (var group : panel.groups()) {
            DebugScreenEntries.register(idnt, new AvoidDebugScreenEntry(idnt, group, panel));
        }
    }

    public static Panel[] getPanels() {
        return map.values().toArray(Panel[]::new);
    }

    public static void addCategory(Identification id, DebugCategory category) {
        categories.put(id, new AvoidDebugCategory(category, new DebugEntryCategory(COToNative.from(category.title()), category.sortKey())));
    }

    public static DebugCategory[] getCategories() {
        return categories.values().stream()
                                  .map(AvoidDebugCategory::avoid)
                                  .toArray(DebugCategory[]::new);
    }
}
