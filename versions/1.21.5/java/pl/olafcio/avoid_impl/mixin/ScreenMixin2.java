package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Style;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pl.olafcio.avoid.net.click_action.annotations.ClientOnly;
import pl.olafcio.avoid.net.nbt.NbtNative;
import pl.olafcio.avoid_impl.net.click_action.ClickActions;
import pl.olafcio.backported.BackportedClickEvents;

@Mixin(Screen.class)
public class ScreenMixin2 {
    @WrapOperation(at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;error(Ljava/lang/String;Ljava/lang/Object;)V", ordinal = 1), method = "handleComponentClicked")
    private static void defaultHandleGameClickEvent__custom(Logger instance, String s, Object o, Operation<Void> original, @Local(argsOnly = true) Style style) {
        if (style.getClickEvent() instanceof BackportedClickEvents.Custom custom) {
            var clickAction = ClickActions.MAP.get(custom.id());
            if (clickAction != null) {
                clickAction.acceptClient(custom.payload().map(NbtNative::convertFrom).orElse(null));

                if (!clickAction.getClass().isAssignableFrom(ClientOnly.class))

                return;
            }
        }

        original.call(instance, s, o);
    }
}
