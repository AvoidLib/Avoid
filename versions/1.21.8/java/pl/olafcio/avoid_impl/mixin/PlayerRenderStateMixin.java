package pl.olafcio.avoid_impl.mixin;

import net.minecraft.client.renderer.entity.state.PlayerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import pl.olafcio.avoid_impl.mixininterface.IPlayerRenderState;

@Mixin(PlayerRenderState.class)
public class PlayerRenderStateMixin implements IPlayerRenderState {
    @Unique
    private Boolean deadmau;

    @Override
    public Boolean avoid$deadmau5() {
        return deadmau;
    }

    @Override
    public void avoid$deadmau5(Boolean value) {
        deadmau = value;
    }
}
