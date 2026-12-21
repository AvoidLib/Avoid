package pl.olafcio.avoid.net.debug_f3.event;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.mods.event.Cancellable;
import pl.olafcio.avoid.net.debug_f3.DebugHUD;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid.net.id.Identification;

import java.util.Objects;

/**
 * Fires when {@link DebugHUD#addPanel DebugHUD.addPanel(...)} is called.
 * <br/><br/>
 * This currently isn't fired for non-Avoid panels.<br/>
 * If you want to listen for non-Avoid stuff, you can listen to external element groups - see: {@link DebugHUDElementGroupAddEvent}
 */
@ApiStatus.Experimental
public final class DebugHUDPanelAddEvent extends Cancellable {
    private final Identification id;
    private final Panel panel;

    public DebugHUDPanelAddEvent(Identification id, Panel panel) {
        this.id = id;
        this.panel = panel;
    }

    public Identification id() {
        return id;
    }

    public Panel panel() {
        return panel;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (DebugHUDPanelAddEvent) obj;
        return Objects.equals(this.id, that.id) &&
               Objects.equals(this.panel, that.panel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, panel);
    }

    @Override
    public String toString() {
        return "DebugPanelAddEvent[" +
                "id=" + id + ", " +
                "panel=" + panel + ']';
    }

}
