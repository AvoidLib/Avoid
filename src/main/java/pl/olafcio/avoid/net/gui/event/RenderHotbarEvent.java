package pl.olafcio.avoid.net.gui.event;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.mods.event.Cancellable;
import pl.olafcio.avoid.net.fog.delta.TickTracker;
import pl.olafcio.avoid.net.screen.Drawer;

@ApiStatus.Experimental
public final class RenderHotbarEvent extends Cancellable {
    private final Drawer drawer;
    private final TickTracker tickTracker;
    private final float heightmul;

    public RenderHotbarEvent(Drawer drawer, TickTracker tickTracker, float heightmul) {
        this.drawer = drawer;
        this.tickTracker = tickTracker;
        this.heightmul = heightmul;
    }

    public Drawer drawer() {
        return drawer;
    }

    public TickTracker tickTracker() {
        return tickTracker;
    }

    public float heightmul() {
        return heightmul;
    }

    @Override
    public String toString() {
        return "RenderHotbarEvent[" +
                "drawer=" + drawer + ", " +
                "tickTracker=" + tickTracker + ", " +
                "heightmul=" + heightmul + ']';
    }
}
