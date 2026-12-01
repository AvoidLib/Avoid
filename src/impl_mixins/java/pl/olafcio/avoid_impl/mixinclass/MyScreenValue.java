package pl.olafcio.avoid_impl.mixinclass;

import net.minecraft.client.gui.screens.Screen;
import pl.olafcio.avoid.net.screen.ScreenMarker;
import pl.olafcio.avoid.net.screen.eventvalue.ScreenValue;
import pl.olafcio.avoid_impl.mixininterface.IScreen;
import pl.olafcio.avoid_impl.net.screen.AvoidScreen;
import pl.olafcio.avoid_impl.net.screen.NativeScreen;
import pl.olafcio.avoid_impl.net.screen.NativeScreenNative;

public class MyScreenValue extends ScreenValue {
    public Screen mc;
    private pl.olafcio.avoid.net.screen.Screen avoid;

    public MyScreenValue(Screen scr) {
        mc = scr;
    }

    @Override
    public pl.olafcio.avoid.net.screen.Screen getScreen() {
        if (avoid == null)
            avoid = NativeScreenNative.create((IScreen) mc);

        return avoid;
    }

    @Override
    public void setScreen(pl.olafcio.avoid.net.screen.Screen screen) {
        avoid = screen;
        mc = new AvoidScreen(screen);
    }

    @Override
    public void setScreen(ScreenMarker screen) {
        var in = (NativeScreen) screen.create();

        avoid = in;
        mc = in.realScreen;
    }
}
