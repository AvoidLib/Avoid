package pl.olafcio.avoid_impl.net.scoreboard;

import net.minecraft.world.scores.criteria.ObjectiveCriteria;
import pl.olafcio.avoid.net.scoreboard.ScoreboardColumn;

public abstract class NativeColumn extends ScoreboardColumn {
    public abstract ObjectiveCriteria criteria();
}
