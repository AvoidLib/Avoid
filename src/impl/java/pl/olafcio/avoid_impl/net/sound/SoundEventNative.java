package pl.olafcio.avoid_impl.net.sound;

import org.jetbrains.annotations.NotNull;
import pl.olafcio.avoid.net.sound.SoundEvent;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

public class SoundEventNative {
    public static @NotNull SoundEvent convertFrom(net.minecraft.sounds.SoundEvent val) {
        return new SoundEvent(
                IdentificationNative.convertFrom(val.location()),
                val.fixedRange().isEmpty() ? null : val.fixedRange().get()
        );
    }
}
