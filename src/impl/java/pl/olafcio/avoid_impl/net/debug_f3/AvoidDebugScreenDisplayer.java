package pl.olafcio.avoid_impl.net.debug_f3;

import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.resources.Identifier;
import pl.olafcio.avoid.net.debug_f3.panel.Element;

import java.util.ArrayList;
import java.util.Collection;

public class AvoidDebugScreenDisplayer implements DebugScreenDisplayer {
    private final ArrayList<Element> out;

    public AvoidDebugScreenDisplayer(ArrayList<Element> out) {
        this.out = out;
    }

    @Override
    public void addPriorityLine(String string) {
        // out.add(new Element(string));
    }

    @Override
    public void addLine(String string) {
        // out.add(new Element(string));
    }

    @Override
    public void addToGroup(Identifier identifier2, Collection<String> collection) {
        for (var string : collection)
            out.add(new Element(string));
    }

    @Override
    public void addToGroup(Identifier identifier2, String string) {
        out.add(new Element(string));
    }
}
