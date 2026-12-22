package pl.olafcio.avoid_impl.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;

import java.util.concurrent.ConcurrentHashMap;

import pl.olafcio.avoid_impl.mixininterface.IRenderPipeline;

@Mixin(RenderPipeline.class)
public class RenderPipelineMixin implements IRenderPipeline {
    private final ConcurrentHashMap<ResourceLocation, RenderType> cache
            = new ConcurrentHashMap<>();

    @Override
    public ConcurrentHashMap<ResourceLocation, RenderType> avoid$cache() {
        return cache;
    }
}
