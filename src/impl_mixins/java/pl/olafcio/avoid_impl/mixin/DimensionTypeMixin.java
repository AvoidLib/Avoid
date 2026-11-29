package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid_impl.internal.VResourceKey;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;
import pl.olafcio.avoid_impl.net.server.event.ServerDimensionLoadStartEvent;

import java.nio.file.Path;

@Mixin(DimensionType.class)
public class DimensionTypeMixin {
    @WrapMethod(method = "getStorageFolder")
    private static Path getStorageFolder(ResourceKey<Level> resourceKey, Path path, Operation<Path> original) {
        var event = new ServerDimensionLoadStartEvent(IdentificationNative.convertFrom(VResourceKey.identifier(resourceKey)), path, original.call(resourceKey, path));

        EventManager.fire(event);

        return event.getPath();
    }
}
