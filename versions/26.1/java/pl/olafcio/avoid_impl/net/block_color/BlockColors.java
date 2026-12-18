package pl.olafcio.avoid_impl.net.block_color;

import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import pl.olafcio.avoid.net.block_color.BlockColor;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid_impl.net.block.Blocks;
import pl.olafcio.avoid_impl.net.block.pos.BlockPosNative;
import pl.olafcio.avoid_impl.net.world.WorldNative;
import pl.olafcio.avoid_impl.net.world.block_data.BlockDataNative;

import java.util.HashMap;
import java.util.List;

public final class BlockColors {
    private BlockColors() {}

    public static HashMap<net.minecraft.client.color.block.BlockTintSource, Block> map
            = new HashMap<>();

    public static void register(Identification blockID, BlockColor blockColor) {
        if (map != null) {
            // Init
            map.put(convert(blockColor), Blocks.get(blockID));
        } else {
            // Dynamic
            Minecraft.getInstance().getBlockColors().register(List.of(convert(blockColor)), Blocks.get(blockID));
        }
    }

    private static net.minecraft.client.color.block.BlockTintSource convert(BlockColor blockColor) {
        return new BlockTintSource() {
            @Override
            public int color(BlockState state) {
                return blockColor.getColor(
                        BlockDataNative.convertFrom(state),
                        null,
                        null,
                        -1
                );
            }

            @Override
            public int colorInWorld(BlockState blockState, BlockAndTintGetter blockAndTintGetter, BlockPos blockPos) {
                return blockColor.getColor(
                        BlockDataNative.convertFrom(blockState),
                        // Apparently this is non-null. Better to stay safe...
                        blockAndTintGetter == null ? null : WorldNative.makeRestricted(blockAndTintGetter),
                        blockPos == null ? null : BlockPosNative.convert(blockPos),
                        blockState.getLightEmission()
                );
            }
        };
    }
}
