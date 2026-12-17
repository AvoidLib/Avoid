package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.HashMap;
import java.util.Map;

@Mixin(DebugScreenEntries.class)
public class DebugScreenEntriesMixin {
    @WrapOperation(at = @At(value = "INVOKE", target = "Ljava/util/Map;of(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;"), method = "<clinit>")
    private static <K, V> Map<K, V> clinit__createProfiles(K k1, V v1, K k2, V v2, Operation<Map<K, V>> original) {
        return original.call(k1, new HashMap<>((Map<?, ?>) v1), k2, new HashMap<>((Map<?, ?>) v2));
    }
}
