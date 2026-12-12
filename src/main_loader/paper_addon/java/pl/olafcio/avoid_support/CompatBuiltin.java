package pl.olafcio.avoid_compat;

import pl.olafcio.avoid.api.Avoid;
import pl.olafcio.avoid.mods.AvoidMod;
import pl.olafcio.avoid.mods.event.EventHandler;
import pl.olafcio.avoid.mods.events_loader.ModEnablingEvent;
import pl.olafcio.avoid.net.chat.component.Components;

import pl.olafcio.avoid.net.datapack.pack.DatapackCompatibility;
import pl.olafcio.avoid_impl.net.datapack.pack.Datapack;

public class CompatBuiltin extends AvoidMod {
    @EventHandler
    public void onModEnabling(ModEnablingEvent event) {
        var datapack = new Datapack(id, Components.literal(name), Components.literal("(Avoid plugin pack) " + description), DatapackCompatibility.COMPATIBLE, mod.getModFile().getPath());

        try {
            datapack.load();
            datapack.enable();
        } catch (Exception e) {
            Avoid.LOGGER.warn("Failed to apply datapack of '%s'".formatted(id));
        }
    }
}
