package pl.olafcio.avoid.net.block_color;

import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.Nullable;
import pl.olafcio.avoid.net.block.pos.BlockPos;
import pl.olafcio.avoid.net.world.World;
import pl.olafcio.avoid.net.world.block_data.BlockData;

/// Extend this class if you're using the {@link BlockColors} API.
@ApiStatus.Experimental
public abstract class BlockColor {
    public abstract int getColor(BlockData blockData, @Nullable World limitedWorld, @Nullable BlockPos blockPos, int lightEmission);
}
