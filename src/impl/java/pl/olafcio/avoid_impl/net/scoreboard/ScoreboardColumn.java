package pl.olafcio.avoid_impl.net.scoreboard;

import net.minecraft.world.scores.criteria.ObjectiveCriteria;
import pl.olafcio.avoid.net.chat.component.Colors;

import java.util.concurrent.ConcurrentHashMap;

public class ScoreboardColumn {
    private ScoreboardColumn() {}

    private static final ConcurrentHashMap<Colors, pl.olafcio.avoid.net.scoreboard.ScoreboardColumn> KILL_COUNT
                   = new ConcurrentHashMap<>();

    public static pl.olafcio.avoid.net.scoreboard.ScoreboardColumn KILL_COUNT_TEAM(Colors color) {
        return KILL_COUNT.computeIfAbsent(color, z -> new KillCountTeam(color));
    }

    private static final class KillCountTeam extends NativeColumn implements pl.olafcio.avoid.net.scoreboard.ScoreboardColumn.KillCountTeam {
        private final Colors color;

        public KillCountTeam(Colors color) {
            this.color = color;
        }

        @Override
        public ObjectiveCriteria criteria() {
            return ObjectiveCriteria.TEAM_KILL[color.getIndex()];
        }
    }

    private static final ConcurrentHashMap<Colors, pl.olafcio.avoid.net.scoreboard.ScoreboardColumn> KILLED_BY
                   = new ConcurrentHashMap<>();

    public static pl.olafcio.avoid.net.scoreboard.ScoreboardColumn KILLED_BY_TEAM(Colors color) {
        return KILLED_BY.computeIfAbsent(color, z -> new KilledByTeam(color));
    }

    private static final class KilledByTeam extends NativeColumn implements pl.olafcio.avoid.net.scoreboard.ScoreboardColumn.KilledByTeam {
        private final Colors color;

        public KilledByTeam(Colors color) {
            this.color = color;
        }

        @Override
        public ObjectiveCriteria criteria() {
            return ObjectiveCriteria.KILLED_BY_TEAM[color.getIndex()];
        }
    }
}
