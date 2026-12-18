package pl.olafcio.avoid.net.connection.player_info;

import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.player.PlayerProfile;
import pl.olafcio.avoid.net.player.gamemode.GameMode;

import java.util.function.Supplier;

public record PlayerInfo(
        PlayerProfile profile,
        Supplier<PlayerSkin> skinLookup,
        GameMode gameMode,
        boolean showHat,
        int latency,
        int tabListOrder,
        BaseComponent<?> tabListDisplayName,
        PlayerChatSession chatSession

        // TODO SignedMessageValidator
) {}
