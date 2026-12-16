package pl.olafcio.avoid_impl.net.block_color;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.Block;
import pl.olafcio.avoid.net.block_color.BlockColor;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid_impl.net.block.Blocks;
import pl.olafcio.avoid_impl.net.block.pos.BlockPosNative;
import pl.olafcio.avoid_impl.net.world.WorldNative;
import pl.olafcio.avoid_impl.net.world.block_data.BlockDataNative;

import java.util.HashMap;

public final class BlockColors {
    private BlockColors() {}

    public static HashMap<net.minecraft.client.color.block.BlockColor, Block> map
            = new HashMap<>();

    public static void register(Identification blockID, BlockColor blockColor) {
        if (map != null) {
            // Init
            map.put(convert(blockColor), Blocks.get(blockID));
        } else {
            // Dynamic
            Minecraft.getInstance().getBlockColors().register(convert(blockColor), Blocks.get(blockID));
        }
    }

    private static net.minecraft.client.color.block.BlockColor convert(BlockColor blockColor) {
        return (blockState, blockAndTintGetter, blockPos, i) -> blockColor.getColor(
                BlockDataNative.convertFrom(blockState),
                blockAndTintGetter == null ? null : WorldNative.makeRestricted(blockAndTintGetter),
                blockPos == null ? null : BlockPosNative.convert(blockPos),
                i
        );
    }
}
