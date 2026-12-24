package pl.olafcio.avoid.net.scoreboard;

import pl.olafcio.avoid.annotations.ShowAs;
import pl.olafcio.avoid.net.chat.component.Colors;

@SuppressWarnings("InstantiationOfUtilityClass")
public class DisplayMode {
    @ShowAs("private")
    protected DisplayMode() {}

    public static final DisplayMode LIST = new DisplayMode();
    public static final DisplayMode SIDEBAR = new DisplayMode();
    public static final DisplayMode BELOW_NAME = new DisplayMode();

    public static DisplayMode TEAM(Colors color) {
        return pl.olafcio.avoid_impl.net.scoreboard.DisplayMode.TEAM(color);
    }
}
