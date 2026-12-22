package pl.olafcio.avoid_impl.mixininterface;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

import java.util.concurrent.ConcurrentHashMap;

public interface IRenderPipeline {
    ConcurrentHashMap<ResourceLocation, RenderType> avoid$cache();
}
