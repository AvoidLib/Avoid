package pl.olafcio.avoid_impl.net.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.util.RandomSource;
import pl.olafcio.avoid.net.sound.ClientSound;
import pl.olafcio.avoid.net.sound.SoundAttenuation;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;
import pl.olafcio.avoid_impl.net.sound.category.SoundCategoryNative;

public class Sounds {
    public static void play(ClientSound sound) {
        Minecraft.getInstance().getSoundManager().play(new SimpleSoundInstance(
                IdentificationNative.convert(sound.getID()),
                SoundCategoryNative.convert(sound.getCategory()),
                sound.getVolume(), sound.getPitch(),
                RandomSource.create(),
                sound.isLooping(),
                sound.getDelay(),
                sound.getAttenuation() == SoundAttenuation.NONE ? SoundInstance.Attenuation.NONE : SoundInstance.Attenuation.LINEAR,
                sound.getX(), sound.getY(), sound.getZ(),
                sound.isRelative()
        ));
    }
}
