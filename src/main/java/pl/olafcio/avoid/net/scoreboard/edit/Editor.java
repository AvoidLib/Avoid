package pl.olafcio.avoid.net.scoreboard.edit;

import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.scoreboard.DisplayMode;
import pl.olafcio.avoid.net.scoreboard.NumberFormat;
import pl.olafcio.avoid.net.scoreboard.ScoreboardColumn;

public interface Editor {
    void title(BaseComponent<?> text);
    void renderType(ScoreboardColumn.RenderType renderType);
    void autoUpdate(boolean value);
    void numberFormat(@Nullable NumberFormat numberFormat);
    void displayMode(DisplayMode displayMode);
}
