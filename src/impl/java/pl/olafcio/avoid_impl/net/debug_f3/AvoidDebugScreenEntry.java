package pl.olafcio.avoid_impl.net.debug_f3;

import net.minecraft.client.gui.components.debug.DebugEntryCategory;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;
import pl.olafcio.avoid.net.debug_f3.panel.Element;
import pl.olafcio.avoid.net.debug_f3.panel.ElementGroup;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid_impl.net.chat.converter.COToNative;

import java.util.Arrays;

public record AvoidDebugScreenEntry(Identifier panelID, ElementGroup group, Panel panel) implements DebugScreenEntry {
    @Override
    public void display(DebugScreenDisplayer debugScreenDisplayer, @Nullable Level level, @Nullable LevelChunk levelChunk, @Nullable LevelChunk levelChunk2) {
        debugScreenDisplayer.addToGroup(panelID, Arrays.stream(group.display())
                                                       .map(Element::getText)
                                                       .map(COToNative::from)
                                                       .map(Component::getString)
                                                       .toList());
    }

    @Override
    public boolean isAllowed(boolean bl) {
        return group.shouldShow(bl);
    }

    @Override
    public DebugEntryCategory category() {
        return DebugHUD.categories.get(panel.category()).mc();
    }
}
