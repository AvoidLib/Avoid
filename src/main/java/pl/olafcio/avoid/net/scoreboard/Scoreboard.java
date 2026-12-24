package pl.olafcio.avoid.net.scoreboard;

import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.chat.component.Components;

import java.util.Optional;

public record Scoreboard(
        BaseComponent<?> title,
        ScoreboardColumn column,
        ScoreboardColumn.RenderType renderType,
        boolean autoUpdate,
        Optional<NumberFormat> numberFormat
) {
    public Scoreboard(
            BaseComponent<?> title,
            ScoreboardColumn column,
            ScoreboardColumn.RenderType renderType,
            boolean autoUpdate,
            @Nullable NumberFormat numberFormat
    ) {
        this(title, column, renderType, autoUpdate, Optional.ofNullable(numberFormat));
    }

    public Scoreboard(
            BaseComponent<?> title,
            ScoreboardColumn column,
            ScoreboardColumn.RenderType renderType,
            @Nullable NumberFormat numberFormat
    ) {
        this(title, column, renderType, true, numberFormat);
    }

    public Scoreboard(
            BaseComponent<?> title,
            ScoreboardColumn column,
            @Nullable NumberFormat numberFormat
    ) {
        this(title, column, ScoreboardColumn.RenderType.NUMBER, numberFormat);
    }

    public Scoreboard(
            BaseComponent<?> title
    ) {
        this(title, ScoreboardColumn.DUMMY, new NumberFormat.Fixed(Components.literal("")));
    }
}
