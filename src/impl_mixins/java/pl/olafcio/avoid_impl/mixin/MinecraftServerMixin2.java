package pl.olafcio.avoid_impl.mixin;

import net.minecraft.nbt.Tag;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.olafcio.avoid.net.nbt.NbtNative;
import pl.olafcio.avoid_impl.net.click_action.ClickActions;

import java.util.Optional;

@Mixin(MinecraftServer.class)
public class MinecraftServerMixin2 {
    @Inject(at = @At("HEAD"), method = "handleCustomClickAction", cancellable = true)
    public void handleCustomClickAction(Identifier identifier, Optional<Tag> optional, CallbackInfo ci) {
        var clickAction = ClickActions.MAP.get(identifier);
        if (clickAction != null) {
            clickAction.acceptServer(optional.map(NbtNative::convertFrom).orElse(null));
            ci.cancel();
        }
    }
}
