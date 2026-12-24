package pl.olafcio.avoid.net.sound;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.annotations.env.ClientOnly;
import pl.olafcio.avoid.errors.ImproperEnvironment;
import pl.olafcio.avoid.platform.AvoidWrappedLoader;
import pl.olafcio.avoid.platform.RunningEnv;

@ApiStatus.Experimental
public final class Sounds {
    private Sounds() {}

    @ClientOnly
    public static void play(ClientSound sound) {
        if (AvoidWrappedLoader.getRunningEnvironment() != RunningEnv.CLIENT)
            throw new ImproperEnvironment("[Sounds#play] This can only be used on the client!");

        pl.olafcio.avoid_impl.net.sound.Sounds.play(sound);
    }
}
