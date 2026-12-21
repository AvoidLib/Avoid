package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.ResourceKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.debug_f3.event.DebugHUDElementGroupAddEvent;
import pl.olafcio.avoid_impl.internal.VResourceKey;
import pl.olafcio.avoid_impl.net.debug_f3.ElementGroupNative;

import java.util.HashMap;
import java.util.Map;

@Mixin(DebugScreenEntries.class)
public class DebugScreenEntriesMixin {
    @WrapOperation(at = @At(value = "INVOKE", target = "Ljava/util/Map;of(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;"), method = "<clinit>")
    private static <K, V> Map<K, V> clinit__createProfiles(K k1, V v1, K k2, V v2, Operation<Map<K, V>> original) {
        return original.call(k1, new HashMap<>((Map<?, ?>) v1), k2, new HashMap<>((Map<?, ?>) v2));
    }

    // Temporary fix?.. doesn't work on mods' debugentries.
    @WrapOperation(at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Registry;register(Lnet/minecraft/core/WritableRegistry;Lnet/minecraft/resources/ResourceKey;Ljava/lang/Object;)Ljava/lang/Object;"), method = "bootstrap")
    private static <V, T extends V> T register(WritableRegistry<V> registry, ResourceKey<V> key, T value, Operation<T> original) {
        var event = new DebugHUDElementGroupAddEvent(
                ElementGroupNative.convert(VResourceKey.identifier(key), (DebugScreenEntry) value)
        );

        EventManager.fire(event);

        if (event.isCancelled())
            return null;

        return original.call(registry, key, value);
    }
}
