package pl.olafcio.avoid.net.client.event;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.mods.event.Cancellable;
import pl.olafcio.avoid.net.connection.ServerAddress;
import pl.olafcio.avoid.net.connection.Transfer;

import java.util.Objects;

/**
 * Fired when the client joins a multiplayer server.
 */
@ApiStatus.Experimental
public final class ClientJoinServerEvent extends Cancellable {
    private final ServerAddress address;
    private final boolean quickPlay;
    private final @Nullable Transfer transfer;

    public ClientJoinServerEvent(ServerAddress address, boolean quickPlay, @Nullable Transfer transfer) {
        this.address = address;
        this.quickPlay = quickPlay;
        this.transfer = transfer;
    }

    public ServerAddress address() {
        return address;
    }

    public boolean quickPlay() {
        return quickPlay;
    }

    public @Nullable Transfer transfer() {
        return transfer;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ClientJoinServerEvent) obj;
        return Objects.equals(this.address, that.address) &&
                this.quickPlay == that.quickPlay &&
                Objects.equals(this.transfer, that.transfer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(address, quickPlay, transfer);
    }

    @Override
    public String toString() {
        return "ClientJoinServerEvent[" +
                "address=" + address + ", " +
                "quickPlay=" + quickPlay + ", " +
                "transfer=" + transfer + ']';
    }
}
