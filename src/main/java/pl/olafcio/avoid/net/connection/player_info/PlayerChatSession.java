package pl.olafcio.avoid.net.connection.player_info;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.annotations.refactor.Discouraged;

import java.util.Objects;
import java.util.UUID;

@ApiStatus.Experimental
@Discouraged(reason = "This is weird")
public final class PlayerChatSession {
    private final UUID sessionID;

    public PlayerChatSession(UUID sessionID) {
        this.sessionID = sessionID;
    }

    public UUID sessionID() {
        return sessionID;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (PlayerChatSession) obj;
        return Objects.equals(this.sessionID, that.sessionID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sessionID);
    }

    @Override
    public String toString() {
        return "PlayerChatSession[" +
                "sessionID=" + sessionID + ']';
    }
}
