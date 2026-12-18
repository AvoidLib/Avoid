package pl.olafcio.avoid.net.debug_f3.panel;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.debug_f3.DebugCategory;
import pl.olafcio.avoid.net.debug_f3.DebugHUD;
import pl.olafcio.avoid.net.id.Identification;

import java.util.ArrayList;
import java.util.List;

/**
 * A Debug HUD panel.
 * @see DebugHUD
 * @since v2.3
 */
@SuppressWarnings("ClassCanBeRecord")
@ApiStatus.Experimental
public class Panel {
    private final String title;
    private final int color;
    private final List<ElementGroup> groups;
    private final Side side;
    private final Identification category;

    /**
     * Constructs a panel for the Debug HUD (F3).
     * <br/><br/>
     * If you want to register it, use {@link pl.olafcio.avoid.net.debug_f3.DebugHUD#addPanel(pl.olafcio.avoid.net.id.Identification, Panel) DebugHUD.addPanel(id, this)}.
     * @param title The panel title. <b>Only shown in MC >=26.4.</b>
     * @param color The panel accent color. <b>Only shown in MC >=26.4.</b>
     * @param side The panel self-alignment ({@linkplain Side#LEFT left} / {@linkplain Side#RIGHT right}).
     * @param category The ID of a {@link DebugCategory}.
     * @param groups The panel elements.
     */
    public Panel(String title, int color, Side side, Identification category, ElementGroup... groups) {
        this.title = title;
        this.color = color;
        this.side = side;
        this.category = category;
        this.groups = new ArrayList<>(List.of(groups));
    }

    public final String title() {
        return title;
    }

    public final int color() {
        return color;
    }

    public final List<ElementGroup> groups() {
        return groups;
    }

    public final Identification category() {
        return category;
    }

    public final Side side() {
        return side;
    }

    @Override
    public final String toString() {
        return "Panel[" +
                "title=" + title + ", " +
                "color=" + color + ", " +
                "align=" + side + ", " +
                "category=" + category + ", " +
                "groups=" + groups + ']';
    }

    public enum Side {
        LEFT,
        RIGHT
    }
}
