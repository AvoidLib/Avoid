package pl.olafcio.avoid.net.entity_server.event;

import pl.olafcio.avoid.annotations.refactor.NeverRemoval;
import pl.olafcio.avoid.mods.event.Cancellable;
import pl.olafcio.avoid.net.entity.Entity;
import pl.olafcio.avoid.net.player.Player;

@NeverRemoval
public final class ServerEntityInteractEvent extends Cancellable {
    /**
     * @deprecated Use {@link #getVictim()} instead.
     */
    @Deprecated(forRemoval = true, since = "v2.4")
    public final Entity victim;

    /**
     * @deprecated Use {@link #getInteracter()} instead.
     */
    @Deprecated(forRemoval = true, since = "v2.4")
    public final Player attacker;

    public ServerEntityInteractEvent(Entity victim, Player attacker) {
        this.victim = victim;
        this.attacker = attacker;
    }

    public Player getInteracter() {
        return attacker;
    }

    public Entity getVictim() {
        return victim;
    }
}
