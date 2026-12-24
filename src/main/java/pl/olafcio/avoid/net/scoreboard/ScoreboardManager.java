package pl.olafcio.avoid.net.scoreboard;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.net.chat.component.Components;
import pl.olafcio.avoid.net.scoreboard.edit.Columns;
import pl.olafcio.avoid.net.scoreboard.edit.Editor;

@ApiStatus.Experimental
public class ScoreboardManager {
    private ScoreboardManager() {}

    /**
     * Creates the scoreboard with the given ID.<br/>
     * Throws {@link IllegalArgumentException} if the ID is already taken.
     */
    public static void register(String id, Scoreboard scoreboard) {
        pl.olafcio.avoid_impl.net.scoreboard.ScoreboardManager.register(id, scoreboard);
    }

    /**
     * Creates a scoreboard with the given ID, and the name set as a literal composed of the ID.<br/>
     * Throws {@link IllegalArgumentException} if the ID is already taken.
     */
    public static void register(String id) {
        register(id, new Scoreboard(Components.literal(id)));
    }

    /**
     * Returns an editing context for the scoreboard with the given ID.<br/>
     * Throws {@link IllegalArgumentException} if the ID is not found.
     */
    public static Editor edit(String id) {
        return pl.olafcio.avoid_impl.net.scoreboard.ScoreboardManager.edit(id);
    }

    /**
     * Returns a column editing context for the scoreboard with the given ID.<br/>
     * Throws {@link IllegalArgumentException} if the ID is not found.
     */
    public static Columns columns(String id) {
        return pl.olafcio.avoid_impl.net.scoreboard.ScoreboardManager.columns(id);
    }

    /**
     * Returns the scoreboard under the given ID.<br/>
     * May be null.
     */
    @Nullable
    public static Scoreboard get(String id) {
        return pl.olafcio.avoid_impl.net.scoreboard.ScoreboardManager.get(id);
    }

    /**
     * Removes the scoreboard under the given ID, and returns true if it was removed.<br/>
     * A value of {@code false} means the scoreboard wasn't found.
     */
    public static boolean remove(String id) {
        return pl.olafcio.avoid_impl.net.scoreboard.ScoreboardManager.remove(id);
    }
}
