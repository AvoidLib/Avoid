package pl.olafcio.avoid.net.debug_f3.event;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid.net.id.Identification;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * If you want to exclude a debug HUD from rendering, not permanent.
 */
@ApiStatus.Experimental
public final class DebugHUDPanelFilterEvent {
    private final Map<Panel, RenderPanel> panels;

    public DebugHUDPanelFilterEvent(Map<Panel, RenderPanel> panels) {
        this.panels = panels;
    }

    public Map<Panel, RenderPanel> panels() {
        return panels;
    }

    /**
     * @param id The ID of the panel to get.
     * @return Returns the {@link Panel} object for the given ID.<br/>
     *         May be {@code null}.
     * @since v2.5
     */
    @Nullable
    public Panel getPanel(Identification id) {
        for (var entry : panels.entrySet())
            if (entry.getValue().id().equals(id))
                return entry.getKey();

        return null;
    }

    /**
     * @param id The ID of the panel to get.
     * @return Returns the {@link RenderPanel} object for the given ID.<br/>
     *         May be {@code null}.
     * @since v2.5
     */
    @Nullable
    public RenderPanel getRenderPanel(Identification id) {
        for (var val : panels.values())
            if (val.id().equals(id))
                return val;

        return null;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (DebugHUDPanelFilterEvent) obj;
        return Objects.equals(this.panels, that.panels);
    }

    @Override
    public int hashCode() {
        return Objects.hash(panels);
    }

    @Override
    public String toString() {
        return "DebugHUDPanelFilterEvent[" +
                "panels=" + panels + ']';
    }

    @ApiStatus.Experimental
    public static class RenderPanel {
        private final Identification id;
        private final List<BaseComponent<?>> lines;

        public RenderPanel(Identification id, List<BaseComponent<?>> lines) {
            this.id = id;
            this.lines = lines;
        }

        public Identification id() {
            return id;
        }

        public List<BaseComponent<?>> lines() {
            return lines;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) return true;
            if (obj == null || obj.getClass() != this.getClass()) return false;
            var that = (RenderPanel) obj;
            return Objects.equals(this.id, that.id) &&
                   Objects.equals(this.lines, that.lines);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, lines);
        }

        @Override
        public String toString() {
            return "RenderPanel[" +
                    "id=" + id + ", " +
                    "lines=" + lines + ']';
        }
    }
}
