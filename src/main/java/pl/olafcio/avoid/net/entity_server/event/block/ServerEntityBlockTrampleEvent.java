package pl.olafcio.avoid.net.entity_server.event.block;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.annotations.ShowAs;
import pl.olafcio.avoid.mods.event.Cancellable;
import pl.olafcio.avoid.net.block.pos.BlockPos;
import pl.olafcio.avoid.net.entity.Entity;
import pl.olafcio.avoid.mods.event_group.EntityEvent;
import pl.olafcio.avoid.net.world.block_data.BlockData;
import pl.olafcio.avoid.net.world.World;

@ApiStatus.Experimental
public final class ServerEntityBlockTrampleEvent extends Cancellable implements EntityEvent {
    @ShowAs("private")public final Entity entity;
    @ShowAs("private")public final World world;
    @ShowAs("private")public final BlockData blockData;
    @ShowAs("private")public final BlockPos blockPos;

    public ServerEntityBlockTrampleEvent(Entity entity, World world, BlockData blockData, BlockPos blockPos) {
        this.entity = entity;
        this.world = world;
        this.blockData = blockData;
        this.blockPos = blockPos;
    }

    @Override
    public Entity getEntity() {
        return entity;
    }

    public World getWorld() {
        return world;
    }

    public BlockPos getBlockPos() {
        return blockPos;
    }

    public BlockData getBlockData() {
        return blockData;
    }
}
