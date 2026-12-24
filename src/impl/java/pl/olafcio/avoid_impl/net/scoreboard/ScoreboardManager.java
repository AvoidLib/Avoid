package pl.olafcio.avoid_impl.net.scoreboard;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.numbers.BlankFormat;
import net.minecraft.network.chat.numbers.FixedFormat;
import net.minecraft.network.chat.numbers.StyledFormat;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ScoreAccess;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.criteria.ObjectiveCriteria;
import org.apache.commons.lang3.function.BooleanConsumer;
import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.chat.component.ChatStyle;
import pl.olafcio.avoid.net.chat.component.Colors;
import pl.olafcio.avoid.net.entity.Entity;
import pl.olafcio.avoid.net.scoreboard.*;
import pl.olafcio.avoid.net.scoreboard.DisplayMode;
import pl.olafcio.avoid.net.scoreboard.ScoreboardColumn;
import pl.olafcio.avoid.net.scoreboard.edit.Column;
import pl.olafcio.avoid.net.scoreboard.edit.Columns;
import pl.olafcio.avoid.net.scoreboard.edit.Editor;
import pl.olafcio.avoid_impl.AvoidInternal;
import pl.olafcio.avoid_impl.net.chat.converter.COFromNative;
import pl.olafcio.avoid_impl.net.chat.converter.COToNative;
import pl.olafcio.avoid_impl.net.entity.EntityNative;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

public class ScoreboardManager {
    private ScoreboardManager() {}

    public static void register(String id, Scoreboard scoreboard) {
        AvoidInternal.getServer().getScoreboard().addObjective(
                id,
                Objects.requireNonNull(convertColumn(scoreboard.column()), "Failed to convert " + scoreboard.column()),
                COToNative.from(scoreboard.title()),
                convertRenderType(scoreboard.renderType()),
                scoreboard.autoUpdate(),
                convertNumberFormat(scoreboard.numberFormat().orElse(null))
        );
    }

    private static ObjectiveCriteria.RenderType convertRenderType(ScoreboardColumn.RenderType renderType) {
        return renderType == ScoreboardColumn.RenderType.NUMBER ? ObjectiveCriteria.RenderType.INTEGER : ObjectiveCriteria.RenderType.HEARTS;
    }

    @Nullable
    public static Scoreboard get(String id) {
        var objective = AvoidInternal.getServer().getScoreboard().getObjective(id);
        if (objective == null)
            return null;

        return new Scoreboard(
                COFromNative.from(objective.getDisplayName()),
                convertColumn(objective.getCriteria()),
                convertRenderType(objective.getRenderType()),
                objective.displayAutoUpdate(),
                convertNumberFormat(objective.numberFormat())
        );
    }

    private static @Nullable NumberFormat convertNumberFormat(net.minecraft.network.chat.numbers.NumberFormat numberFormat) {
        return numberFormat == null ? null :
               numberFormat instanceof FixedFormat(var text)   ? new NumberFormat.Fixed(COFromNative.from(text)) :
               numberFormat instanceof StyledFormat(var style) ? new NumberFormat.Styled(convertStyle(style)) :
               numberFormat instanceof BlankFormat             ? new NumberFormat.Blank() :
                                                                 null;
    }

    private static ScoreboardColumn.RenderType convertRenderType(ObjectiveCriteria.RenderType renderType) {
        return renderType == ObjectiveCriteria.RenderType.INTEGER ? ScoreboardColumn.RenderType.NUMBER : ScoreboardColumn.RenderType.HEARTS;
    }

    private static ChatStyle convertStyle(Style style) {
        var out = new ChatStyle();

        COFromNative.fromStyle(out.fun(), style);

        return out;
    }

    /**
     * Removes the scoreboard under the given ID, and returns true if it was removed.<br/>
     * A value of {@code false} means the scoreboard wasn't found.
     */
    public static boolean remove(String id) {
        var objective = AvoidInternal.getServer().getScoreboard().getObjective(id);
        if (objective == null)
            return false;

        AvoidInternal.getServer().getScoreboard().removeObjective(objective);
        return true;
    }

    private static net.minecraft.network.chat.numbers.NumberFormat convertNumberFormat(NumberFormat numberFormat) {
        return numberFormat == null ? null :
               numberFormat instanceof NumberFormat.Fixed(var text)   ? new FixedFormat(COToNative.from(text))        :
               numberFormat instanceof NumberFormat.Blank             ? BlankFormat.INSTANCE                          :
               numberFormat instanceof NumberFormat.Styled(var style) ? new StyledFormat(COToNative.fromStyle(style)) :
                                                            null;
    }

    private static ObjectiveCriteria convertColumn(ScoreboardColumn column) {
        return column == ScoreboardColumn.ARMOR ? ObjectiveCriteria.ARMOR :
               column == ScoreboardColumn.DUMMY ? ObjectiveCriteria.DUMMY :
               column == ScoreboardColumn.AIR   ? ObjectiveCriteria.AIR   :
               column == ScoreboardColumn.FOOD  ? ObjectiveCriteria.FOOD  :
               column == ScoreboardColumn.HEALTH ? ObjectiveCriteria.HEALTH :
               column == ScoreboardColumn.DEATH_COUNT ? ObjectiveCriteria.DEATH_COUNT :
               column == ScoreboardColumn.KILL_COUNT_ALL ? ObjectiveCriteria.KILL_COUNT_ALL :
               column == ScoreboardColumn.KILL_COUNT_PLAYERS ? ObjectiveCriteria.KILL_COUNT_PLAYERS :
               column == ScoreboardColumn.TRIGGER ? ObjectiveCriteria.TRIGGER :
               column == ScoreboardColumn.XP_LEVEL ? ObjectiveCriteria.LEVEL :
               column == ScoreboardColumn.XP_POINTS ? ObjectiveCriteria.EXPERIENCE :
               column instanceof NativeColumn nc ? nc.criteria() :
                null;
    }

    private static ScoreboardColumn convertColumn(ObjectiveCriteria column) {
        return column == ObjectiveCriteria.ARMOR ? ScoreboardColumn.ARMOR :
               column == ObjectiveCriteria.DUMMY ? ScoreboardColumn.DUMMY :
               column == ObjectiveCriteria.AIR   ? ScoreboardColumn.AIR   :
               column == ObjectiveCriteria.FOOD  ? ScoreboardColumn.FOOD  :
               column == ObjectiveCriteria.HEALTH ? ScoreboardColumn.HEALTH :
               column == ObjectiveCriteria.DEATH_COUNT ? ScoreboardColumn.DEATH_COUNT :
               column == ObjectiveCriteria.KILL_COUNT_ALL ? ScoreboardColumn.KILL_COUNT_ALL :
               column == ObjectiveCriteria.KILL_COUNT_PLAYERS ? ScoreboardColumn.KILL_COUNT_PLAYERS :
               column == ObjectiveCriteria.TRIGGER ? ScoreboardColumn.TRIGGER :
               column == ObjectiveCriteria.LEVEL ? ScoreboardColumn.XP_LEVEL :
               column == ObjectiveCriteria.EXPERIENCE ? ScoreboardColumn.XP_POINTS :
               column.getName().startsWith("teamkill.") ? ScoreboardColumn.KILL_COUNT_TEAM(Colors.valueOf(column.getName().substring(9).toUpperCase())) :
               column.getName().startsWith("killedByTeam.") ? ScoreboardColumn.KILLED_BY_TEAM(Colors.valueOf(column.getName().substring(9).toUpperCase())) :
                null;
    }

    public static Editor edit(String id) {
        var objective = AvoidInternal.getServer().getScoreboard().getObjective(id);
        if (objective == null)
            throw new IllegalArgumentException("[ScoreboardManager#edit] Scoreboard under ID '%s' not found".formatted(id));

        return new Editor() {
            @Override
            public void title(BaseComponent<?> text) {
                objective.setDisplayName(COToNative.from(text));
            }

            @Override
            public void renderType(ScoreboardColumn.RenderType renderType) {
                objective.setRenderType(convertRenderType(renderType));
            }

            @Override
            public void autoUpdate(boolean value) {
                objective.setDisplayAutoUpdate(value);
            }

            @Override
            public void numberFormat(@Nullable NumberFormat numberFormat) {
                objective.setNumberFormat(convertNumberFormat(numberFormat));
            }

            @Override
            public void displayMode(DisplayMode displayMode) {
                AvoidInternal.getServer().getScoreboard().setDisplayObjective(Objects.requireNonNull(convert(displayMode), "[Editor#displayMode] Failed to convert display mode '%s'".formatted(displayMode)), objective);
            }
        };
    }

    private static @Nullable DisplaySlot convert(DisplayMode displayMode) {
        return displayMode == DisplayMode.LIST       ? DisplaySlot.LIST       :
               displayMode == DisplayMode.BELOW_NAME ? DisplaySlot.BELOW_NAME :
               displayMode == DisplayMode.SIDEBAR    ? DisplaySlot.SIDEBAR    :
               displayMode instanceof pl.olafcio.avoid_impl.net.scoreboard.DisplayMode.TeamDisplayMode tdm ? tdm.getDisplaySlot() :
                                    null;
    }

    public static Columns columns(String id) {
        var objective = AvoidInternal.getServer().getScoreboard().getObjective(id);
        if (objective == null)
            throw new IllegalArgumentException("[ScoreboardManager#columns] Scoreboard under ID '%s' not found".formatted(id));

        return new MyColumns(objective);
    }

    private static class MyColumns implements Columns {
        private final Objective objective;

        public MyColumns(Objective objective) {
            this.objective = objective;
        }

        @Override
        public Column add(UUID uuid, BaseComponent<?> text) {
            var score = AvoidInternal.getServer().getScoreboard().getOrCreatePlayerScore(new ScoreHolder() {
                @Override
                public String getScoreboardName() {
                    return uuid.toString();
                }

                @Override
                public Component getDisplayName() {
                    return COToNative.from(text);
                }
            }, objective);

            return new MyColumn(score);
        }

        @Override
        public Column add(Entity entity) {
            var score = AvoidInternal.getServer().getScoreboard().getOrCreatePlayerScore(
                    EntityNative.convert(entity),
                    objective
            );

            return new MyColumn(score);
        }

        private class MyColumn implements Column {
            private final ScoreAccess score;

            public MyColumn(ScoreAccess score) {
                this.score = score;
                score.reset();
            }

            @Override
            public Column add(int number) {
                score.add(number);
                return this;
            }

            @Override
            public Column set(int number) {
                score.set(number);
                return this;
            }

            @Override
            public Column format(NumberFormat numberFormat) {
                score.numberFormatOverride(convertNumberFormat(numberFormat));
                return this;
            }

            @Override
            public Column lock() {
                score.lock();
                return this;
            }

            @Override
            public Column unlock() {
                score.unlock();
                return this;
            }

            @Override
            public int get() {
                return score.get();
            }

            @Override
            public BaseComponent<?> display() {
                return COFromNative.from(score.display());
            }

            @Override
            public Column display(Consumer<BaseComponent<?>> consumer) {
                consumer.accept(display());
                return this;
            }

            @Override
            public Column display(BaseComponent<?> component) {
                score.display(COToNative.from(component));
                return this;
            }

            @Override
            public Column get(IntConsumer consumer) {
                consumer.accept(get());
                return this;
            }

            @Override
            public Column add(UUID uuid, BaseComponent<?> text) {
                return MyColumns.this.add(uuid, text);
            }

            @Override
            public Column add(Entity entity) {
                return MyColumns.this.add(entity);
            }

            @Override
            public boolean isLocked() {
                return score.locked();
            }

            @Override
            public Column isLocked(BooleanConsumer consumer) {
                consumer.accept(isLocked());
                return this;
            }
        }
    }
}
