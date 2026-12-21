package pl.olafcio.avoid_impl.net.debug_f3;

import net.minecraft.client.gui.components.debug.DebugCustomRenderer;
import net.minecraft.client.gui.components.debug.DebugFact;
import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.resources.Identifier;
import pl.olafcio.avoid.net.chat.component.Components;
import pl.olafcio.avoid.net.debug_f3.panel.Element;
import pl.olafcio.avoid_impl.net.chat.converter.COFromNative;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Consumer;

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
    public void addToGroup(DebugGroup group, Collection<String> lines) {
        for (var string : lines)
            out.add(new Element(string));
    }

    @Override
    public void addToGroup(DebugGroup group, String line) {
        out.add(new Element(line));
    }

    @Override
    public void addFactToGroup(DebugGroup group, String name, Consumer<DebugFact> builder) {
        var fact = new DebugFact();

        builder.accept(fact);

        out.add(new Element(Components.literal(name)
                                      .append(Components.literal(": "))
                                      .append(COFromNative.from(fact.result())), Element.Align.LEFT));
    }

    @Override
    public void addToGroup(DebugGroup group, DebugCustomRenderer customRenderer) {
        // no-op
    }
}
