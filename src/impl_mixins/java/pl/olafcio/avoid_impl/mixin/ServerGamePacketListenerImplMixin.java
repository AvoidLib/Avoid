package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.brigadier.suggestion.Suggestions;
import net.minecraft.network.Connection;
import net.minecraft.network.DisconnectionDetails;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerCommonPacketListenerImpl;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.server.players.PlayerList;
import net.minecraft.world.entity.player.Abilities;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.player_server.event.ServerPlayerQuitEvent;
import pl.olafcio.avoid_impl.net.chat.converter.COFromNative;
import pl.olafcio.avoid_impl.net.chat.converter.COToNative;
import pl.olafcio.avoid.net.command_server.event.ServerCommandSuggestEvent;
import pl.olafcio.avoid.net.command_server.suggestions.Suggestion;
import pl.olafcio.avoid.net.player.PlayerNative;
import pl.olafcio.avoid.net.player_server.event.ServerPlayerKickEvent;
import pl.olafcio.avoid.net.player_server.event.ServerPlayerUpdateAbilitiesEvent;
import pl.olafcio.avoid_common.Either;
import pl.olafcio.avoid_impl.net.payload.AvoidPayload;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

@Mixin(value = ServerGamePacketListenerImpl.class, priority = 900)
public abstract class ServerGamePacketListenerImplMixin extends ServerCommonPacketListenerImpl {
    @Shadow
    public abstract ServerPlayer getPlayer();

    @Shadow
    public ServerPlayer player;

    public ServerGamePacketListenerImplMixin(MinecraftServer minecraftServer, Connection connection, CommonListenerCookie commonListenerCookie) {
        super(minecraftServer, connection, commonListenerCookie);
    }

    @WrapOperation(at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/player/Abilities;flying:Z", opcode = Opcodes.PUTFIELD), method = "handlePlayerAbilities")
    public void handlePlayerAbilities__flying(Abilities instance, boolean value, Operation<Void> original) {
        var event = new ServerPlayerUpdateAbilitiesEvent(
                PlayerNative.convertFrom(getPlayer()),
                value
        );

        EventManager.fire(event);

        if (event.isCancelled()) {
            this.getPlayer().onUpdateAbilities();
        } else {
            original.call(instance, value);
        }
    }

    @WrapOperation(at = @At(value = "INVOKE", target = "Lnet/minecraft/server/players/PlayerList;broadcastSystemMessage(Lnet/minecraft/network/chat/Component;Z)V"), method = "removePlayerFromWorld")
    public void removePlayerFromWorld__broadcastSystemMessage(PlayerList instance, Component component, boolean bl, Operation<Void> original) {
        var event = new ServerPlayerQuitEvent(
                PlayerNative.convertFrom(getPlayer()),
                COFromNative.from(component)
        );

        EventManager.fire(event);

        if (!event.isMessageSuppressed()) {
            if (event.isMessageChanged())
                component = COToNative.from(event.getMessage());

            original.call(instance, component, bl);
        }
    }

    @Override
    public void disconnect(DisconnectionDetails disconnectionDetails) {
        var event = new ServerPlayerKickEvent(
                PlayerNative.convertFrom(getPlayer()),
                COFromNative.from(disconnectionDetails.reason())
        );

        EventManager.fire(event);

        if (event.isCancelled())
            return;

        if (event.isReasonChanged())
            disconnectionDetails = new DisconnectionDetails(
                    COToNative.from(event.getReason()),
                    disconnectionDetails.report(),
                    disconnectionDetails.bugReportLink()
            );

        super.disconnect(disconnectionDetails);
    }

    @WrapOperation(at = @At(value = "INVOKE", target = "Ljava/util/concurrent/CompletableFuture;thenAccept(Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;"), method = "handleCustomCommandSuggestions")
    public CompletableFuture handleCustomCommandSuggestions__thenAccept(CompletableFuture instance, Consumer<Suggestions> consumer, Operation<CompletableFuture> original, ServerboundCommandSuggestionPacket serverboundCommandSuggestionPacket) {
        return original.call(instance, (Consumer<Suggestions>) (x -> {
            var event = new ServerCommandSuggestEvent(
                    serverboundCommandSuggestionPacket.getCommand(),
                    x.getList().stream()
                               .map(sg -> new Suggestion(
                                       sg.getRange().getStart(),
                                       sg.getRange().getEnd(),
                                       sg.getText(),
                                       sg.getTooltip() == null                  ? null                                :
                                       sg.getTooltip() instanceof Component cmp ? Either.left(COFromNative.from(cmp)) :
                                                                                  Either.right(sg.getTooltip().getString())
                               ))
                               .toList()
            );

            EventManager.fire(event);

            if (event.isCancelled())
                return;

            consumer.accept(x);
        }));
    }

    @Inject(at = @At("HEAD"), method = "handleCustomPayload", cancellable = true)
    public void handleCustomPayload(ServerboundCustomPayloadPacket serverboundCustomPayloadPacket, CallbackInfo ci) {
        if (serverboundCustomPayloadPacket.payload() instanceof AvoidPayload.Payload payload) {
            ci.cancel();  // Cancelling so that Fabric doesn't kick for invalid packet
            payload.payload.acceptServer(PlayerNative.convertFrom(player));
        }
    }
}
