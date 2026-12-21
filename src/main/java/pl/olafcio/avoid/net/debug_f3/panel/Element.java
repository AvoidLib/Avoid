package pl.olafcio.avoid.net.debug_f3.panel;

import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.chat.component.Components;

/**
 * A single line in an {@linkplain ElementGroup element group}.
 * @see Panel
 * @since v2.3
 */
@ApiStatus.Experimental
@NullMarked
public class Element {
    private       BaseComponent<?> text;
    private final Align align;

    /**
     * <b>Note:</b> The component's styles may be ignored on some Minecraft versions.
     */
    public Element(BaseComponent<?> text, Align align) {
        this.text = text;
        this.align = align;
    }

    public Element(String text, Align align) {
        this.text = Components.literal(text);
        this.align = align;
    }

    public Element(String text) {
        this.text = Components.literal(text);
        this.align = Align.LEFT;
    }

    public BaseComponent<?> getText() {
        return text;
    }

    public void setText(BaseComponent<?> text) {
        this.text = text;
    }

    public final Align getAlign() {
        return align;
    }

    @Override
    public final String toString() {
        return "Element[" +
                "text=" + text + ", " +
                "align=" + align + ']';
    }

    public enum Align {
        LEFT,
        CENTER,
        RIGHT
    }
}
