package pl.olafcio.avoid_impl.net.debug_f3;

import pl.olafcio.avoid.net.debug_f3.DebugCategory;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid.net.id.Identification;

import java.util.HashMap;
import java.util.LinkedHashMap;

public final class DebugHUD {
    private DebugHUD() {}

    public static final LinkedHashMap<Identification, Panel> map
                  = new LinkedHashMap<>();

    public static final HashMap<Identification, AvoidDebugCategory> categories
                  = new HashMap<>();

    public static void addPanel(Identification id, Panel panel) {
    }
    public static Panel[] getPanels() {
        return map.values().toArray(Panel[]::new);
    }

    public static void addCategory(Identification id, DebugCategory category) {
    }

    public static DebugCategory[] getCategories() {
        return categories.values().stream()
                                  .map(AvoidDebugCategory::avoid)
                                  .toArray(DebugCategory[]::new);
    }
}
