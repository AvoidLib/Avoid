package pl.olafcio.avoid_impl.net.sound;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid.net.sound.SoundEvent;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

public class SoundsUni {
    public static void register(Identification id, SoundEvent sound) {
        Registry.register(BuiltInRegistries.SOUND_EVENT, IdentificationNative.convert(id), SoundEventNative.convert(sound));
    }
}
