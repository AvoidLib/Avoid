package pl.olafcio.avoid_impl.mixininterface;

import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;

import java.util.Optional;

public interface IClickHandler {
    void avoid$customClickActionPerformed(ResourceLocation identifier, Optional<Tag> optional);
}
