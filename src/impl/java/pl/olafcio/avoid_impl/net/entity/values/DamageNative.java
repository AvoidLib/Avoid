package pl.olafcio.avoid_impl.net.entity.values;

import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.annotations.Native;
import pl.olafcio.avoid_impl.net.entity.EntityNative;
import pl.olafcio.avoid.net.entity.values.Damage;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;
import pl.olafcio.avoid_impl.net.world.vect3.Vect3Native;

@Native
@ApiStatus.Internal
public final class DamageNative {
    @ApiStatus.Internal
    private DamageNative() {}

    public static Damage convert(DamageSource damageSource, RegistryAccess registryAccess) {
        return new Damage(
                IdentificationNative.convertFrom(registryAccess.lookupOrThrow(Registries.DAMAGE_TYPE)
                                                               .getKey(damageSource.type())),
                damageSource.getEntity()       == null ? null : EntityNative.convertFromTry(damageSource.getEntity()),
                damageSource.getDirectEntity() == null ? null : EntityNative.convertFromTry(damageSource.getDirectEntity()),
                damageSource.getSourcePosition() == null ? null : Vect3Native.convert(damageSource.getSourcePosition())
        );
    }

    public static DamageSource convertFrom(Damage damage, RegistryAccess registryAccess) {
        return new DamageSource(
                registryAccess.lookupOrThrow(Registries.DAMAGE_TYPE)
                              .getOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, IdentificationNative.convert(damage.source()))),

                damage.directEntity() == null ? null : EntityNative.convert(damage.directEntity()),
                damage.causingEntity() == null ? null : EntityNative.convert(damage.causingEntity()),
                damage.damageSourcePosition() == null ? null : Vect3Native.convertFrom(damage.damageSourcePosition())
        );
    }
}
