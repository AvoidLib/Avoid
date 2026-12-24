package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.PlayerChatMessage;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.chat_server.event.ServerChatReceivedEvent;
import pl.olafcio.avoid.net.player.PlayerNative;
import pl.olafcio.avoid.net.player_server.event.ServerPlayerJoinEvent;
import pl.olafcio.avoid_impl.net.chat.converter.COFromNative;
import pl.olafcio.avoid_impl.net.chat.converter.COToNative;

import java.util.function.Predicate;

@Mixin(PlayerList.class)
public class PlayerListMixin {
    @Inject(at = @At("HEAD"), method = "broadcastChatMessage(Lnet/minecraft/network/chat/PlayerChatMessage;Ljava/util/function/Predicate;Lnet/minecraft/server/level/ServerPlayer;Lnet/minecraft/network/chat/ChatType$Bound;)V", cancellable = true)
    public void broadcastChatMessage(PlayerChatMessage playerChatMessage, Predicate<ServerPlayer> predicate, @Nullable ServerPlayer serverPlayer, ChatType.Bound bound, CallbackInfo ci) {
        if (serverPlayer != null) {
            var event = new ServerChatReceivedEvent(playerChatMessage.signedContent(), PlayerNative.convertFrom(serverPlayer));

            EventManager.fire(event);

            if (event.isCancelled())
                ci.cancel();
        }
    }

    @WrapOperation(at = @At(value = "INVOKE", target = "Lnet/minecraft/server/players/PlayerList;broadcastSystemMessage(Lnet/minecraft/network/chat/Component;Z)V"), method = "placeNewPlayer")
    public void placeNewPlayer__broadcastSystemMessage(PlayerList instance, Component component, boolean bl, Operation<Void> original, Connection connection, ServerPlayer serverPlayer) {
        var event = new ServerPlayerJoinEvent(
                PlayerNative.convertFrom(serverPlayer),
                COFromNative.from(component)
        );

        EventManager.fire(event);

        if (!event.isMessageSuppressed()) {
            if (event.isMessageChanged())
                component = COToNative.from(event.getMessage());

            original.call(instance, component, bl);
        }
    }
}
