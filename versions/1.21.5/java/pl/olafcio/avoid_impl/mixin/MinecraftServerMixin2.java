package pl.olafcio.avoid_impl.mixin;

import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import pl.olafcio.avoid.net.nbt.NbtNative;
import pl.olafcio.avoid_impl.mixininterface.IClickHandler;
import pl.olafcio.avoid_impl.net.click_action.ClickActions;

import java.util.Optional;

@Mixin(MinecraftServer.class)
public class MinecraftServerMixin2 implements IClickHandler {
    @Override
    public void avoid$customClickActionPerformed(ResourceLocation identifier, Optional<Tag> optional) {
        var clickAction = ClickActions.MAP.get(identifier);
        if (clickAction != null) {
            clickAction.acceptServer(optional.map(NbtNative::convertFrom).orElse(null));
        }
    }
}
