package pl.olafcio.avoid.net.player_server.event;

import pl.olafcio.avoid.annotations.refactor.NeverRemoval;
import pl.olafcio.avoid.mods.event_group.PlayerEvent;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.player.Player;

/**
 * Fired when a player leaves the server.
 */
@NeverRemoval
public final class ServerPlayerQuitEvent implements PlayerEvent {
    private final Player player;
    private final BaseComponent<?> originalMessage;

    private BaseComponent<?> message;
    private boolean reasonChanged = false;
    private boolean suppressed = false;

    public ServerPlayerQuitEvent(Player player, BaseComponent<?> message) {
        this.player = player;
        this.message =
        this.originalMessage = message;
    }

    public Player getPlayer() {
        return player;
    }

    public BaseComponent<?> getMessage() {
        return message;
    }

    public BaseComponent<?> getOriginalMessage() {
        return originalMessage;
    }

    public void setMessage(BaseComponent<?> value) {
        this.message = value;
        this.reasonChanged = true;
        this.suppressed = false;
    }

    public void suppressMessage() {
        this.suppressed = true;
    }

    public boolean isMessageChanged() {
        return reasonChanged;
    }

    public boolean isMessageSuppressed() {
        return suppressed;
    }
}
