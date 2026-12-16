package pl.olafcio.avoid_impl.net.debug_f3;

import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.util.LinkedHashMap;

public final class DebugHUD {
    private DebugHUD() {}

    public static final LinkedHashMap<Identification, Panel> map
                  = new LinkedHashMap<>();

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
}
