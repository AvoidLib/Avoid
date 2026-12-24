package pl.olafcio.avoid.net.scoreboard;

import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.chat.component.ChatStyle;

public sealed interface NumberFormat {
    record Blank() implements NumberFormat {}
    record Fixed(BaseComponent<?> text) implements NumberFormat {}
    record Styled(ChatStyle style) implements NumberFormat {}
}
