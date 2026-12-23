package pl.olafcio.avoid_impl.mixin.accessors;

import net.minecraft.client.gui.components.spectator.SpectatorGui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(SpectatorGui.class)
public interface ISpectatorGui {
    @Invoker("getHotbarAlpha")
    float avoid$getHotbarAlpha();
}
