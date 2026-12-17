package pl.olafcio.avoid.net.debug_f3;

import pl.olafcio.avoid.net.chat.component.BaseComponent;

/**
 * A category for debug HUD customization <i>(F3+F6)</i>.
 * @param title The category's name.
 * @param sortKey The sort-of index for the category.<br/>
 *                &emsp;&emsp;&emsp;&emsp;&nbsp;&ensp;&nbsp;&nbsp;
 *                {@linkplain Float#MIN_VALUE} if you want it to be always the first,<br/>&emsp;&emsp;&emsp;&emsp;&nbsp;&ensp;&nbsp;&nbsp;
 *                {@linkplain Float#MAX_VALUE} if you want it to be always the last.
 */
public record DebugCategory(BaseComponent<?> title, float sortKey) {
    /// 2.0F is the last sortKey on {@link net.minecraft.client.gui.components.debug.DebugEntryCategory DebugEntryCategory}
    private static float i = 2.0F;

    public DebugCategory(BaseComponent<?> title) {
        this(title, ++i);
    }
}
