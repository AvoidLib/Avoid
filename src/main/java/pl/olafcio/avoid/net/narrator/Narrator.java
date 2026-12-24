package pl.olafcio.avoid.net.narrator;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.platform.AvoidWrappedLoader;
import pl.olafcio.avoid.platform.RunningEnv;

/**
 * A namespace for using the narrator.
 */
@ApiStatus.Experimental
public final class Narrator {
    private Narrator() {}

    /**
     * Says {@code text} with the narrator.
     * @throws UnsupportedOperationException If invoked from the server.
     */
    public static void say(String text, boolean interrupt)
           throws UnsupportedOperationException
    {
        if (AvoidWrappedLoader.getRunningEnvironment() != RunningEnv.CLIENT)
            throw new UnsupportedOperationException("[Narrator#say] This can only be used on the client!");

        pl.olafcio.avoid_impl.net.narrator.Narrator.say(text, interrupt);
    }
}
