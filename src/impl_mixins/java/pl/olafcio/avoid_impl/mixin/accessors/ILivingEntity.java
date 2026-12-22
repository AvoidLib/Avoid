package pl.olafcio.avoid_impl.mixin.accessors;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LivingEntity.class)
public interface ILivingEntity {
    @Invoker("getHurtSound")
    @Nullable
    SoundEvent avoid$getHurtSound(DamageSource damageSource);

    @Invoker("getDeathSound")
    @Nullable
    SoundEvent avoid$getDeathSound();
}
