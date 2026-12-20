package pl.olafcio.avoid_impl.net.debug_f3;

import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;
import pl.olafcio.avoid.net.debug_f3.panel.ElementGroup;

public enum ElementGroupNative {
    ;

    public static ElementGroup convert(Identifier identifier, DebugScreenEntry debugScreenEntry) {
        return debugScreenEntry instanceof AvoidDebugScreenEntry avoid

                ? avoid.group()
                : new NativeElementGroup(identifier, debugScreenEntry);
    }
}
