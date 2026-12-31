package pl.olafcio.avoid.net.payload;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.errors.NotImplementedException;
import pl.olafcio.avoid.net.player.Player;

/**
 * A custom payload is a custom message, sent through the network (either C2S, S2C or both),
 * used to notify the other side about something.
 * <br/><br/>
 * That may be e.g., not limited to, some of the following:
 * <ul>
 *     <li>notifying the other side about an event, such as <i>block breaking</i>;</li>
 *     <li>asking the other side to perform a requested action, such as <i>sending a message</i>;</li>
 *     <li>handshaking with the other side, in the form of letting two sides know about a <i>mod's presence</i>.</li>
 * </ul>
 * <br/><p>
 * A custom payload is similar to a packet, except it actually uses
 * the (literally) {@code minecraft:custom_payload} packet, predefined by Mojang.
 * <br/><br/>
 * This is an advantage, because:
 * <ol>
 *     <li>it doesn't require ordering,</li>
 *     <li>it is compatible with vanilla (although it is mostly no-op there),</li>
 *     <li>it is widely supported, e.g. by stock Paper.</li>
 * </ol>
 */
@ApiStatus.Experimental
public abstract class CustomPayload {
    /**
     * <b>Note:</b> This is not called if {@linkplain pl.olafcio.avoid.net.payload.annotations.NoManual @NoManual} is used.
     */
    public void read(byte[] data) {}

    /**
     * <b>Note:</b> This is not called if {@linkplain pl.olafcio.avoid.net.payload.annotations.NoManual @NoManual} is used.
     */
    public byte[] write() {
        return new byte[]{};
    }

    /**
     * Called after all the {@linkplain pl.olafcio.avoid.net.payload.field.PacketField packet fields} and the bytearray at the end of the packet are read.<br/>
     * Only called when the packet is being received.
     */
    public void onRead() {}

    /**
     * Called before all the {@linkplain pl.olafcio.avoid.net.payload.field.PacketField packet fields} and the bytearray at the end of the packet are written.<br/>
     * Only called when the packet is being sent.
     */
    public void onWrite() {}

    /**
     * Handles the packet on the client.<br/>
     * Cannot be used on C2S (serverbound) packets.
     */
    public void acceptClient() {
        throw new NotImplementedException("'acceptClient' method not implemented on custom-payload: '%s'".formatted(this.getClass().getName()));
    }

    /**
     * The player sending the packet.<br/>
     * May be {@code null}.
     */
    protected Player player;

    /**
     * Handles the packet on the server.<br/>
     * Cannot be used on S2C (clientbound) packets.
     */
    public void acceptServer() {
        throw new NotImplementedException("'acceptServer' method not implemented on custom-payload: '%s'".formatted(this.getClass().getName()));
    }

    public final void acceptServer(Player player) {
        this.player = player;
        this.acceptServer();
    }
}
