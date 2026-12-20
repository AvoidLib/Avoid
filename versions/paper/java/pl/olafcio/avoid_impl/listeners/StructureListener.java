package pl.olafcio.avoid_impl.listeners;

import net.kyori.adventure.key.Key;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.AsyncStructureSpawnEvent;
import org.jetbrains.annotations.NotNull;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid.net.world.chunk_pos.ChunkPos;
import pl.olafcio.avoid.net.world_server.event.ServerWorldStructurePlaceEvent;

public final class StructureListener implements Listener {
    @EventHandler
    public void onAsyncStructureGenerate(AsyncStructureSpawnEvent bukkitEvent) {
        var event = new ServerWorldStructurePlaceEvent(
                getKey(bukkitEvent.getStructure().getStructureType().key()),
                getKey(bukkitEvent.getWorld().key()),
                new ChunkPos(bukkitEvent.getChunkX(), bukkitEvent.getChunkZ())
        );

        EventManager.fire(event);

        if (event.isCancelled())
            bukkitEvent.setCancelled(true);
    }

    private static @NotNull Identification getKey(@NotNull Key key) {
        return new Identification(key.namespace(), key.value());
    }
}
