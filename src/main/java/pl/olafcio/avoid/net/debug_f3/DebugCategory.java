package pl.olafcio.avoid.net.debug_f3;

import net.minecraft.client.gui.components.debug.DebugEntryCategory;
import pl.olafcio.avoid.net.chat.component.BaseComponent;

import java.util.Objects;

/**
 * A category for debug HUD customization <i>(F3+F6)</i>.
 */
public class DebugCategory {
    /// 2.0F is the last sortKey on {@link DebugEntryCategory DebugEntryCategory}
    private static float i = 2.0F;

    private final BaseComponent<?> title;
    private final float sortKey;

    /**
     * @param title   The category's name.
     * @param sortKey The sort-of index for the category.<br/>
     *                &emsp;&emsp;&emsp;&emsp;&nbsp;&ensp;&nbsp;&nbsp;
     *                {@linkplain Float#MIN_VALUE} if you want it to be always the first,<br/>&emsp;&emsp;&emsp;&emsp;&nbsp;&ensp;&nbsp;&nbsp;
     *                {@linkplain Float#MAX_VALUE} if you want it to be always the last.
     */
    public DebugCategory(BaseComponent<?> title, float sortKey) {
        this.title = title;
        this.sortKey = sortKey;
    }

    public DebugCategory(BaseComponent<?> title) {
        this(title, ++i);
    }

    public final BaseComponent<?> title() {
        return title;
    }

    public final float sortKey() {
        return sortKey;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (DebugCategory) obj;
        return Objects.equals(this.title, that.title) &&
                Float.floatToIntBits(this.sortKey) == Float.floatToIntBits(that.sortKey);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(title, sortKey);
    }

    @Override
    public final String toString() {
        return "DebugCategory[" +
                "title=" + title + ", " +
                "sortKey=" + sortKey + ']';
    }

}
