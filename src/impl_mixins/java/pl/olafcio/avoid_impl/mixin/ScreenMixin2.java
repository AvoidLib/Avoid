package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pl.olafcio.avoid.net.click_action.annotations.ClientOnly;
import pl.olafcio.avoid.net.nbt.NbtNative;
import pl.olafcio.avoid_impl.net.click_action.ClickActions;

@Mixin(Screen.class)
public class ScreenMixin2 {
    @WrapOperation(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V"), method = "defaultHandleGameClickEvent")
    private static void defaultHandleGameClickEvent__custom(ClientPacketListener instance, Packet<?> packet, Operation<Void> original, @Local ClickEvent.Custom custom) {
        var clickAction = ClickActions.MAP.get(custom.id());
        if (clickAction != null) {
            clickAction.acceptClient(custom.payload().map(NbtNative::convertFrom).orElse(null));

            if (clickAction.getClass().isAssignableFrom(ClientOnly.class))
                return;
        }

        original.call(instance, packet);
    }
}
