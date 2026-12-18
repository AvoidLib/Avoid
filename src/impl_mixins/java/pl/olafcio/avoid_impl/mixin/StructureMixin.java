package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.world_server.event.ServerWorldStructurePlaceEvent;
import pl.olafcio.avoid_impl.internal.VResourceKey;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.util.Optional;
import java.util.function.Predicate;

@Mixin(Structure.class)
public class StructureMixin {
    @Inject(at = @At(value = "INVOKE", target = "Ljava/util/Optional;isPresent()Z"), method = "generate", cancellable = true)
    public void generate__isPresent(
            Holder<Structure> holder, ResourceKey<Level> resourceKey, RegistryAccess registryAccess,
            ChunkGenerator chunkGenerator, BiomeSource biomeSource, RandomState randomState,
            StructureTemplateManager structureTemplateManager, long l, ChunkPos chunkPos, int i,
            LevelHeightAccessor levelHeightAccessor, Predicate<Holder<Biome>> predicate,
            CallbackInfoReturnable<StructureStart> cir,
            @Local Optional<Structure.GenerationStub> optional
    ) {
        if (optional.isPresent()) {
            var event = new ServerWorldStructurePlaceEvent(
                    IdentificationNative.convertFrom(VResourceKey.identifier(holder.unwrapKey().orElseThrow())),
                    IdentificationNative.convertFrom(VResourceKey.identifier(resourceKey)),
                    new pl.olafcio.avoid.net.world.chunk_pos.ChunkPos(chunkPos.x, chunkPos.z)
            );

            EventManager.fire(event);

            if (event.isCancelled())
                cir.setReturnValue(StructureStart.INVALID_START);
        }
    }
}
