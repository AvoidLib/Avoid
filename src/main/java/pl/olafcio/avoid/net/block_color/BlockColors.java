package pl.olafcio.avoid.net.block_color;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid.platform.RunningEnv;
import pl.olafcio.avoid_platform.AvoidWrappedLoader;

///
/// API for managing block colors.<br/>
/// They affect:
/// - leaves colors,
/// - terrain particles,
/// - tinted block models.
///
@ApiStatus.Experimental
public final class BlockColors {
    @ApiStatus.Internal
    private BlockColors() {}

    /**
     * Registers a block color provider.<br/>
     * The block doesn't have to be yours, but it can be.
     * @param blockID e.g. {@code minecraft:dirt}
     * @param blockColor
     */
    public static void register(Identification blockID, BlockColor blockColor) {
        if (AvoidWrappedLoader.getRunningEnvironment() != RunningEnv.CLIENT)
            return;

        pl.olafcio.avoid_impl.net.block_color.BlockColors.register(blockID, blockColor);
    }
}
