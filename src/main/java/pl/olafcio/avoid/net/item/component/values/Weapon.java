package pl.olafcio.avoid.net.item.component.values;

import pl.olafcio.avoid.net.item.component.TransformingItemComponentValue;

public record Weapon(int itemDamagePerAttack, float disableBlockingForSeconds) {
    public Weapon(int itemDamagePerAttack) {
        this(itemDamagePerAttack, 0.0F);
    }

    public static final class Controller
            implements TransformingItemComponentValue<net.minecraft.world.item.component.Weapon, Weapon>
    {
        @Override
        public Weapon transform(net.minecraft.world.item.component.Weapon value) {
            return new Weapon(value.itemDamagePerAttack(), value.disableBlockingForSeconds());
        }

        @Override
        public net.minecraft.world.item.component.Weapon untransform(Weapon value) {
            return new net.minecraft.world.item.component.Weapon(value.itemDamagePerAttack, value.disableBlockingForSeconds);
        }
    }

    /**
     * @deprecated Note this isn't actually going to get removed, but rather marked as {@code @ShowAs("private")}.
     */
    @Deprecated(forRemoval = true, since = "v2.3")
    public static final _value_type<Weapon> TYPE
                  = new _value_type<>(net.minecraft.world.item.component.Weapon.class, new Controller());

    public static final _value_kind<Weapon> KIND = TYPE;
}
