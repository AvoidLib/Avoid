package pl.olafcio.avoid_impl.net.debug_f3;

import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;
import pl.olafcio.avoid.net.debug_f3.panel.Element;
import pl.olafcio.avoid.net.debug_f3.panel.ElementGroup;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.util.ArrayList;

public class NativeElementGroup extends ElementGroup {
    private final DebugScreenEntry debugScreenEntry;

    public NativeElementGroup(Identifier id, DebugScreenEntry debugScreenEntry) {
        super(IdentificationNative.convertFrom(id));
        this.debugScreenEntry = debugScreenEntry;
    }

    @Override
    public Element[] display() {
        var out = new ArrayList<Element>();
        var dsd = new AvoidDebugScreenDisplayer(out);

        debugScreenEntry.display(dsd, null, null, null);

        return out.toArray(Element[]::new);
    }
}
