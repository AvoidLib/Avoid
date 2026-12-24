package pl.olafcio.avoid_impl.net.scoreboard;

import net.minecraft.ChatFormatting;
import net.minecraft.world.scores.DisplaySlot;
import pl.olafcio.avoid.net.chat.component.Colors;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class DisplayMode {
    private static final ConcurrentHashMap<Colors, pl.olafcio.avoid.net.scoreboard.DisplayMode> KILL_COUNT
                   = new ConcurrentHashMap<>();

    public static pl.olafcio.avoid.net.scoreboard.DisplayMode TEAM(Colors color) {
        return new TeamDisplayMode(DisplaySlot.teamColorToSlot(ChatFormatting.getByCode(color.getCode())));
    }

    static class TeamDisplayMode extends pl.olafcio.avoid.net.scoreboard.DisplayMode {
        private final DisplaySlot displaySlot;

        public TeamDisplayMode(DisplaySlot displaySlot) {
            this.displaySlot = Objects.requireNonNull(displaySlot, "[DisplayMode::TEAM] Team under given color not found");
        }

        public DisplaySlot getDisplaySlot() {
            return displaySlot;
        }
    }
}
