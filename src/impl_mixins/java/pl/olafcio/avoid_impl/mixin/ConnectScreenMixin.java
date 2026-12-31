package pl.olafcio.avoid_impl.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.TransferState;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.level.GameType;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.client.event.ClientJoinServerEvent;
import pl.olafcio.avoid.net.connection.Transfer;
import pl.olafcio.avoid.net.connection.player_info.PlayerChatSession;
import pl.olafcio.avoid.net.connection.player_info.PlayerModel;
import pl.olafcio.avoid.net.connection.player_info.PlayerSkin;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid.net.player.PlayerNative;
import pl.olafcio.avoid.net.player.gamemode.GameMode;
import pl.olafcio.avoid.net.services.list.session.PlayerTexture;
import pl.olafcio.avoid.net.services.list.session.PlayerTextures;
import pl.olafcio.avoid.net.services.list.session.SignatureSpec;
import pl.olafcio.avoid_impl.net.chat.converter.COFromNative;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

///
/// This mixin fires the {@link ClientJoinServerEvent}.
///
@Mixin(ConnectScreen.class)
public class ConnectScreenMixin {
    @Inject(
            at = @At(value = "NEW", target = "(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/network/chat/Component;)Lnet/minecraft/client/gui/screens/ConnectScreen;"),
            method = "startConnecting",
            cancellable = true
    )
    private static void startConnecting(Screen screen, Minecraft minecraft, ServerAddress serverAddress, ServerData serverData, boolean bl, TransferState transferState, CallbackInfo ci) {
        var event = new ClientJoinServerEvent(
                new pl.olafcio.avoid.net.connection.ServerAddress(serverAddress.getHost(), serverAddress.getPort()),
                bl,
                transferState == null
                        ? null
                        : new Transfer(convertCookies(transferState.cookies()), getSeenPlayers(transferState.seenPlayers()), transferState.seenInsecureChatWarning())
        );

        EventManager.fire(event);

        if (event.isCancelled())
            ci.cancel();
    }

    private static Map<UUID, pl.olafcio.avoid.net.connection.player_info.PlayerInfo> getSeenPlayers(Map<UUID, PlayerInfo> uuidPlayerInfoMap) {
        var out = new HashMap<UUID, pl.olafcio.avoid.net.connection.player_info.PlayerInfo>();

        for (var entry : uuidPlayerInfoMap.entrySet()) {
            out.put(entry.getKey(), getValue(entry.getValue()));
        }

        return out;
    }

    private static pl.olafcio.avoid.net.connection.player_info.PlayerInfo getValue(PlayerInfo value) {
        return new pl.olafcio.avoid.net.connection.player_info.PlayerInfo(
                PlayerNative.convertProfile(value.getProfile()),
                () -> new PlayerSkin(getTextures(value.getSkin()), value.getSkin().model() == PlayerModelType.SLIM ? PlayerModel.SLIM : PlayerModel.WIDE),
                getGameMode(value.getGameMode()),
                value.showHat(),
                value.getLatency(),
                value.getTabListOrder(),
                value.getTabListDisplayName() == null
                        ? null
                        : COFromNative.from(value.getTabListDisplayName()),
                value.getChatSession() == null
                        ? null
                        : new PlayerChatSession(value.getChatSession().sessionId())
        );
    }

    private static GameMode getGameMode(GameType gameMode) {
        return gameMode == GameType.ADVENTURE ? GameMode.ADVENTURE :
               gameMode == GameType.CREATIVE  ? GameMode.CREATIVE  :
               gameMode == GameType.SPECTATOR ? GameMode.SPECTATOR :
               gameMode == GameType.SURVIVAL  ? GameMode.SURVIVAL  :
                                                null;
    }

    private static PlayerTextures getTextures(net.minecraft.world.entity.player.PlayerSkin skin) {
        return new PlayerTextures(
                convertTexture(skin.body()),
                convertTexture(skin.cape()),
                convertTexture(skin.elytra()),
                skin.secure() ? SignatureSpec.SIGNED : SignatureSpec.UNSIGNED
        );
    }

    private static PlayerTexture convertTexture(ClientAsset.Texture texture) {
        return texture instanceof ClientAsset.DownloadedTexture dt ? new PlayerTexture(URI.create(dt.url()), Map.of()) :
               null;
    }

    private static Map<Identification, byte[]> convertCookies(Map<Identifier, byte[]> cookies) {
        var out = new HashMap<Identification, byte[]>();

        for (var entry : cookies.entrySet()) {
            out.put(IdentificationNative.convertFrom(entry.getKey()), entry.getValue());
        }

        return out;
    }
}
