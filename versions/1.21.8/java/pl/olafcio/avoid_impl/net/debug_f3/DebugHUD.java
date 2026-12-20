package pl.olafcio.avoid_impl.net.debug_f3;

import pl.olafcio.avoid.net.chat.component.Components;
import pl.olafcio.avoid.net.debug_f3.DebugCategory;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid.net.id.Identification;

import java.util.HashMap;
import java.util.LinkedHashMap;

public final class DebugHUD {
    private DebugHUD() {}

    public static final LinkedHashMap<Identification, Panel> map
                  = new LinkedHashMap<>();

    public static final HashMap<Identification, DebugCategory> categories
                  = new HashMap<>() {{
                        put(Identification.of("minecraft:screen_text"), new DebugCategory(Components.literal("Screen Text")));
                        put(Identification.of("minecraft:renderer"), new DebugCategory(Components.literal("Custom Renderers")));
                  }};

    public static void addPanel(Identification id, Panel panel) {
        map.put(id, panel);
    }

    public static Panel[] getPanels() {
        return map.values().toArray(Panel[]::new);
    }

    public static void addCategory(Identification id, DebugCategory category) {
        categories.put(id, category);
    }

    public static DebugCategory[] getCategories() {
        return categories.values().toArray(DebugCategory[]::new);
    }
}
