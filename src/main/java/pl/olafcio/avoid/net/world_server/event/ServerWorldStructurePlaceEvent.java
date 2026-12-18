package pl.olafcio.avoid.net.world_server.event;

import pl.olafcio.avoid.mods.event.Cancellable;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid.net.world.chunk_pos.ChunkPos;

/**
 * Fired when a structure is generated.
 *
 * @since v2.3
 */
public final class ServerWorldStructurePlaceEvent extends Cancellable {
    private final Identification structureID;
    private final Identification worldID;
    private final ChunkPos chunkPos;

    public ServerWorldStructurePlaceEvent(
            Identification structureID,
            Identification worldID,
            ChunkPos chunkPos
    ) {
        this.structureID = structureID;
        this.worldID = worldID;
        this.chunkPos = chunkPos;
    }

    public Identification structureID() {
        return structureID;
    }

    public Identification worldID() {
        return worldID;
    }

    public ChunkPos chunkPos() {
        return chunkPos;
    }

    @Override
    public String toString() {
        return "ServerWorldStructurePlaceEvent[" +
                "structureID=" + structureID + ", " +
                "worldID=" + worldID + ", " +
                "chunkPos=" + chunkPos + ']';
    }
}
