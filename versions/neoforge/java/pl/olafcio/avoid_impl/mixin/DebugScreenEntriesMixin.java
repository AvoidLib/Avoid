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
    @WrapOperation(at = @At(value = "INVOKE", target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), method = "<clinit>")
    private static <K, V, R> R clinit__createProfiles(Map<K,V> inst, K k, V v, Operation<R> original) {
        return original.call(inst, k, new HashMap<>((Map<?,?>) v));
    }
}
