package pl.olafcio.avoid_impl.net.sound;

import org.jetbrains.annotations.NotNull;
import pl.olafcio.avoid.net.sound.SoundEvent;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.util.Optional;

public class SoundEventNative {
    public static @NotNull SoundEvent convertFrom(net.minecraft.sounds.SoundEvent val) {
        return new SoundEvent(
                IdentificationNative.convertFrom(val.location()),
                val.fixedRange().isEmpty() ? null : val.fixedRange().get()
        );
    }

    public static @NotNull net.minecraft.sounds.SoundEvent convert(SoundEvent val) {
        return new net.minecraft.sounds.SoundEvent(
                IdentificationNative.convert(val.id()),
                Optional.ofNullable(val.fixedRange())
        );
    }
}
