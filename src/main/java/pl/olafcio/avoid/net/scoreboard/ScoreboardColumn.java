package pl.olafcio.avoid.net.scoreboard;

import pl.olafcio.avoid.annotations.ShowAs;
import pl.olafcio.avoid.net.chat.component.Colors;

import java.lang.annotation.*;

public class ScoreboardColumn {
    private final boolean readonly;
    private final RenderType rendertype;

    @ShowAs("private")
    protected ScoreboardColumn() {
        this(false);
    }

    private ScoreboardColumn(boolean readOnly) {
        this(readOnly, RenderType.NUMBER);
    }

    private ScoreboardColumn(boolean readonly, RenderType renderType) {
        this.readonly = readonly;
        this.rendertype = renderType;
    }

    public interface KillCountTeam {}
    public interface KilledByTeam {}

    /**
     * Returns whether the element cannot be overridden.<br/>
     * In other words, whether it is {@link Immutable @Immutable}.
     */
    public boolean isReadonly() {
        return readonly;
    }

    /**
     * Returns the default render type.
     */
    public RenderType renderType() {
        return rendertype;
    }

    /**
     * All values to default to 0.
     */
    @Mutable
    public static final ScoreboardColumn DUMMY = new ScoreboardColumn();

    @Mutable
    public static final ScoreboardColumn TRIGGER = new ScoreboardColumn();

    @Mutable
    public static final ScoreboardColumn DEATH_COUNT = new ScoreboardColumn();

    @Mutable
    public static final ScoreboardColumn KILL_COUNT_PLAYERS = new ScoreboardColumn();

    @Mutable
    public static final ScoreboardColumn KILL_COUNT_ALL = new ScoreboardColumn();

    @Immutable
    public static final ScoreboardColumn HEALTH = new ScoreboardColumn(true, RenderType.HEARTS);

    @Immutable
    public static final ScoreboardColumn FOOD = new ScoreboardColumn(true);

    @Immutable
    public static final ScoreboardColumn AIR = new ScoreboardColumn(true);

    @Immutable
    public static final ScoreboardColumn ARMOR = new ScoreboardColumn(true);

    @Immutable
    public static final ScoreboardColumn XP_POINTS = new ScoreboardColumn(true);

    @Immutable
    public static final ScoreboardColumn XP_LEVEL = new ScoreboardColumn(true);

    @Mutable
    public static ScoreboardColumn KILL_COUNT_TEAM(Colors color) {
        return pl.olafcio.avoid_impl.net.scoreboard.ScoreboardColumn.KILL_COUNT_TEAM(color);
    }

    @Mutable
    public static ScoreboardColumn KILLED_BY_TEAM(Colors color) {
        return pl.olafcio.avoid_impl.net.scoreboard.ScoreboardColumn.KILLED_BY_TEAM(color);
    }

    public enum RenderType {
        NUMBER,
        HEARTS
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    @Target(ElementType.TYPE_USE)
    public @interface Mutable {}

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    @Target(ElementType.TYPE_USE)
    public @interface Immutable {}
}
