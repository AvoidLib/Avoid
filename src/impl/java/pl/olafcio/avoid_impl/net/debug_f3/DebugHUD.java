package pl.olafcio.avoid_impl.net.debug_f3;

import net.minecraft.client.gui.components.debug.DebugEntryCategory;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
import net.minecraft.client.gui.components.debug.DebugScreenProfile;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.debug_f3.DebugCategory;
import pl.olafcio.avoid.net.debug_f3.ProfileNotFoundException;
import pl.olafcio.avoid.net.debug_f3.annotations.InProfile;
import pl.olafcio.avoid.net.debug_f3.event.DebugHUDPanelAddEvent;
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
        var event = new DebugHUDPanelAddEvent(id, panel);
        EventManager.fire(event);
        if (event.isCancelled())
            return;

        map.put(id, panel);

        var panelIdnt = IdentificationNative.convert(id);
        var profiles = DebugScreenProfile.values();  // Can't put into a constant, because god knows what mixins are on it
                                                     // Storing in a variable because Enum#values() clones on call

        for (var group : panel.groups()) {
            var idnt = IdentificationNative.convert(group.id());

            DebugScreenEntries.register(idnt, new AvoidDebugScreenEntry(panelIdnt, group, panel));

            var inProfiles = group.getClass().getDeclaredAnnotationsByType(InProfile.class);
            for (var inProfile : inProfiles) {
                var prof = findProfile(profiles, inProfile.value());
                if (prof == null) {
                    if (inProfile.fail())
                        throw new ProfileNotFoundException("Debug profile under the name '%s' was not found".formatted(inProfile.value()));

                    continue;
                }

                DebugScreenEntries.PROFILES.get(prof).put(idnt, inProfile.status().equals("always_on") ? DebugScreenEntryStatus.ALWAYS_ON :
                                                                                                         DebugScreenEntryStatus.IN_OVERLAY);
            }
        }
    }

    private static DebugScreenProfile findProfile(DebugScreenProfile[] profiles, String profile) {
        for (var prof : profiles) {
            if (prof.getSerializedName().equals(profile)) {
                return prof;
            }
        }

        return null;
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
