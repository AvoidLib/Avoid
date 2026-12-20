package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.debug_f3.event.DebugHUDElementGroupAddEvent;
import pl.olafcio.avoid.net.debug_f3.panel.Element;
import pl.olafcio.avoid.net.debug_f3.panel.ElementGroup;
import pl.olafcio.avoid_impl.net.debug_f3.AvoidDebugScreenEntry;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Mixin(DebugScreenEntries.class)
public class DebugScreenEntriesMixin {
    @WrapOperation(at = @At(value = "INVOKE", target = "Ljava/util/Map;of(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;"), method = "<clinit>")
    private static <K, V> Map<K, V> clinit__createProfiles(K k1, V v1, K k2, V v2, Operation<Map<K, V>> original) {
        return original.call(k1, new HashMap<>((Map<?, ?>) v1), k2, new HashMap<>((Map<?, ?>) v2));
    }

    @Inject(at = @At("HEAD"), method = "register(Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/gui/components/debug/DebugScreenEntry;)Lnet/minecraft/resources/Identifier;", cancellable = true)
    private static void register(Identifier identifier, DebugScreenEntry debugScreenEntry, CallbackInfoReturnable<Identifier> cir) {
        var event = new DebugHUDElementGroupAddEvent(
                debugScreenEntry instanceof AvoidDebugScreenEntry avoid

                        ? avoid.group()
                        : new ElementGroup(IdentificationNative.convertFrom(identifier)) {
                            @Override
                            public Element[] display() {
                                var out = new ArrayList<Element>();
                                var dsd = new MyDebugScreenDisplayer(identifier, out);

                                debugScreenEntry.display(dsd, null, null, null);

                                return out.toArray(Element[]::new);
                            }
                        }
        );

        EventManager.fire(event);

        if (event.isCancelled())
            cir.setReturnValue(identifier);
    }

    private static class MyDebugScreenDisplayer implements DebugScreenDisplayer {
        private final Identifier identifier;
        private final ArrayList<Element> out;

        public MyDebugScreenDisplayer(Identifier identifier, ArrayList<Element> out) {
            this.identifier = identifier;
            this.out = out;
        }

        @Override
        public void addPriorityLine(String string) {
            // out.add(new Element(string));
        }

        @Override
        public void addLine(String string) {
            // out.add(new Element(string));
        }

        @Override
        public void addToGroup(Identifier identifier2, Collection<String> collection) {
            for (var string : collection)
                out.add(new Element(string));
        }

        @Override
        public void addToGroup(Identifier identifier2, String string) {
            out.add(new Element(string));
        }
    }
}
