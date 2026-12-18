package pl.olafcio.avoid.net.connection;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.connection.player_info.PlayerInfo;
import pl.olafcio.avoid.net.id.Identification;

import java.util.Map;
import java.util.UUID;

@ApiStatus.Experimental
public record Transfer(
        Map<Identification, byte[]> cookies,
        Map<UUID, PlayerInfo> seenPlayers,
        boolean seenInsecureChatWarning
) {}
