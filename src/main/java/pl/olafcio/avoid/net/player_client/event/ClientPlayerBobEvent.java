package pl.olafcio.avoid.net.player_client.event;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.player.Player;

@ApiStatus.Experimental
public final class ClientPlayerBobEvent {
    private final Player player;
    private float bob;

    public ClientPlayerBobEvent(Player player, float bob) {
        this.player = player;
        this.bob = bob;
    }

    public Player getPlayer() {
        return player;
    }

    public float getBob() {
        return bob;
    }

    public void setBob(float bob) {
        this.bob = bob;
    }
}
