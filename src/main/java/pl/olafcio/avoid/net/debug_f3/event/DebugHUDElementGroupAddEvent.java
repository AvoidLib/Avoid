package pl.olafcio.avoid.net.debug_f3.event;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.mods.event.Cancellable;
import pl.olafcio.avoid.net.debug_f3.panel.ElementGroup;
import pl.olafcio.avoid.net.id.Identification;

import java.util.Objects;

/**
 * Fired when an element group, whether from Avoid or not, is added.
 */
@ApiStatus.Experimental
public final class DebugHUDElementGroupAddEvent extends Cancellable {
    private final ElementGroup elementGroup;

    public DebugHUDElementGroupAddEvent(ElementGroup elementGroup) {
        this.elementGroup = elementGroup;
    }

    public Identification id() {
        return elementGroup.id();
    }

    public ElementGroup elementGroup() {
        return elementGroup;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (DebugHUDElementGroupAddEvent) obj;
        return Objects.equals(this.elementGroup, that.elementGroup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(elementGroup);
    }

    @Override
    public String toString() {
        return "DebugElementGroupAddEvent[" +
                "elementGroup=" + elementGroup + ']';
    }

}
