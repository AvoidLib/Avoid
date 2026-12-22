package pl.olafcio.avoid.net.entity_server.event;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.mods.event.Cancellable;
import pl.olafcio.avoid.net.entity.Entity;
import pl.olafcio.avoid.net.entity.values.Damage;

@ApiStatus.Experimental
public final class ServerEntityDamageEvent extends Cancellable {
    private final Entity victim;
    private final Damage damage;

    public ServerEntityDamageEvent(Entity victim, Damage damage) {
        this.victim = victim;
        this.damage = damage;
    }

    public Entity getVictim() {
        return victim;
    }

    public Damage getDamage() {
        return damage;
    }
}
