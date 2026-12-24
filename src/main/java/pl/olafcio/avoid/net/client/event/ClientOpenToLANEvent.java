package pl.olafcio.avoid.net.client.event;

import pl.olafcio.avoid.mods.event.NullForceable;
import pl.olafcio.avoid.net.player.gamemode.GameMode;

/**
 * Fired when the integrated server is published.
 * <br/><br/>
 * Typically done via {@code Game Menu > Open to LAN} button or the {@code /publish} command.
 */
public final class ClientOpenToLANEvent extends NullForceable {
    private final GameMode gamemode;
    private final boolean allowCommands;
    private final int port;

    public ClientOpenToLANEvent(GameMode gamemode, boolean allowCommands, int port) {
        this.gamemode = gamemode;
        this.allowCommands = allowCommands;
        this.port = port;
    }

    public GameMode gamemode() {
        return gamemode;
    }

    public boolean allowCommands() {
        return allowCommands;
    }

    public int port() {
        return port;
    }

    @Override
    public String toString() {
        return "ClientOpenToLANEvent[" +
                "gamemode=" + gamemode + ", " +
                "allowCommands=" + allowCommands + ", " +
                "port=" + port + ']';
    }
}
