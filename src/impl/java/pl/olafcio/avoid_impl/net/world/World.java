package pl.olafcio.avoid_impl.net.world;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.gamerules.GameRule;
import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.errors.ImproperEnvironment;
import pl.olafcio.avoid.annotations.Untested;
import pl.olafcio.avoid.annotations.env.ClientOnly;
import pl.olafcio.avoid.annotations.env.ServerOnly;
import pl.olafcio.avoid.annotations.refactor.NeverRemoval;
import pl.olafcio.avoid.net.block.pos.BlockPos;
import pl.olafcio.avoid.net.entity.Entity;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid.net.sound.category.SoundCategory;
import pl.olafcio.avoid.net.world.Highlight;
import pl.olafcio.avoid.net.world.block_data.BlockData;
import pl.olafcio.avoid.net.world.vect3.IVect3;
import pl.olafcio.avoid_impl.AvoidInternal;
import pl.olafcio.avoid_impl.internal.VResourceKey;
import pl.olafcio.avoid_impl.mixin.accessors.ILevel;
import pl.olafcio.avoid_impl.net.block.pos.BlockPosNative;
import pl.olafcio.avoid_impl.net.entity.EntityNative;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;
import pl.olafcio.avoid_impl.net.sound.category.SoundCategoryNative;
import pl.olafcio.avoid_impl.net.world.block_data.BlockDataNative;

import java.util.Arrays;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;

public final class World extends pl.olafcio.avoid.net.world.World {
    final Level level;

    World(Level level) {
        this.level = level;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof World world && world.level == this.level;
    }

    @ApiStatus.Experimental
    @Override
    public Identification getBlockID(BlockPos pos) {
        return IdentificationNative.convertFrom(
                VResourceKey.identifier(
                        level.getBlockState(BlockPosNative.convertFrom(pos))
                             .getBlockHolder()
                             .unwrapKey()
                             .orElseThrow()
                )
        );
    }

    @NeverRemoval
    @Override
    public BlockData getBlock(BlockPos pos) {
        return BlockDataNative.convertFrom(level.getBlockState(BlockPosNative.convertFrom(pos)));
    }

    @NeverRemoval
    @Override
    public Entity getEntity(int id) {
        return EntityNative.convertFrom(level.getEntity(id));
    }

    @ApiStatus.Experimental
    @Override
    public Entity getEntity(UUID uuid) {
        return EntityNative.convertFrom(level.getEntity(uuid));
    }

    @ApiStatus.Experimental
    @Override
    public void eachEntity(Consumer<Entity> callback) {
        var iter = ((ILevel) level).avoid$getEntities().getAll();

        for (var e : iter)
            //noinspection ConstantValue
            if (e != null)
                callback.accept(EntityNative.convertFrom(e));
    }

    @ApiStatus.Experimental
    @Override
    public boolean findEntity(Predicate<Entity> predicate) {
        var iter = ((ILevel) level).avoid$getEntities().getAll();

        for (var e : iter)
            //noinspection ConstantValue
            if (e != null)
                if (predicate.test(EntityNative.convertFrom(e)))
                    return true;

        return false;
    }

    @ApiStatus.Experimental
    @Override
    public Identification getID() {
        return IdentificationNative.convertFrom(VResourceKey.identifier(level.dimension()));
    }

    @ApiStatus.Experimental
    @Override
    public Identification getTypeID() {
        return IdentificationNative.convertFrom(VResourceKey.identifier(level.dimensionTypeRegistration().unwrapKey().orElseThrow()));
    }

    @Untested
    @Override
    public boolean autoSave() {
        return !level.noSave();
    }

    @NeverRemoval
    @Override
    public boolean isOverworld() {
        return level.dimensionTypeRegistration().is(BuiltinDimensionTypes.OVERWORLD);
    }

    @NeverRemoval
    @Override
    public boolean isNether() {
        return level.dimensionTypeRegistration().is(BuiltinDimensionTypes.NETHER);
    }

    @NeverRemoval
    @Override
    public boolean isEnd() {
        return level.dimensionTypeRegistration().is(BuiltinDimensionTypes.END);
    }

    @NeverRemoval
    @Override
    public boolean isVanilla() {
        return isOverworld() || isNether() || isEnd();
    }

    @NeverRemoval
    @Override
    public Identification getBiomeAt(BlockPos pos) {
        return IdentificationNative.convertFrom(
                VResourceKey.identifier(
                    level.getBiomeManager()
                         .getBiome(BlockPosNative.convertFrom(pos))
                         .unwrapKey()
                         .orElseThrow()
                )
        );
    }

    @NeverRemoval
    @Override
    public long getDayTime() {
        return level.getDayTime();
    }

    @NeverRemoval
    @Override
    public long getGameTime() {
        return level.getGameTime();
    }

    @ApiStatus.Experimental
    @Override
    public int getMinY() {
        return level.getMinY();
    }

    @ApiStatus.Experimental
    @Override
    public int getMaxY() {
        return level.getMaxY();
    }

    @Override
    public int getHeight() {
        return level.getHeight();
    }

    @ServerOnly
    @NeverRemoval
    @Override
    public void wakeUpAllPlayers() {
        if (this.level instanceof ServerLevel cast)
            cast.wakeUpAllPlayers();
        else
            throw new ImproperEnvironment("[World#wakeUpAllPlayers] This method can only be ran on server worlds!");
    }

    @Override
    public boolean canHaveWeather() {
        return level.canHaveWeather();
    }

    @Override
    public boolean areFeaturesEnabled(Identification... id) {
        return FeatureFlags.REGISTRY.fromNames(Arrays.stream(id).map(IdentificationNative::convert).toList())
                                    .isSubsetOf(level.enabledFeatures());
    }

    @Override
    public void fizz(BlockPos blockPos) {
        level.levelEvent(1501, BlockPosNative.convertFrom(blockPos), 0);
    }

    @Override
    public void drop(BlockPos blockPosT) {
        var blockPos = BlockPosNative.convertFrom(blockPosT);

        var blockState = level.getBlockState(blockPos);
        var blockEntity = blockState.hasBlockEntity() ? this.level.getBlockEntity(blockPos) : null;

        Block.dropResources(blockState, this.level, blockPos, blockEntity);
    }

    @ServerOnly
    @SuppressWarnings("unchecked")
    @Override
    public <T> T getGameRule(Identification id) {
        if (this.level instanceof ServerLevel cast)
            return cast.getGameRules().get((GameRule<T>) BuiltInRegistries.GAME_RULE.getValue(IdentificationNative.convert(id)));
        else
            throw new ImproperEnvironment("[World#getGameRule] This method can only be ran on server worlds!");
    }

    @ServerOnly
    @Override
    public String getGameRuleAsString(Identification id) {
        if (this.level instanceof ServerLevel cast)
            return cast.getGameRules().getAsString((GameRule<?>) BuiltInRegistries.GAME_RULE.getValue(IdentificationNative.convert(id)));
        else
            throw new ImproperEnvironment("[World#getGameRuleAsString] This method can only be ran on server worlds!");
    }

    @ServerOnly
    @SuppressWarnings("unchecked")
    @Override
    public void setGameRule(Identification id, int value) {
        if (this.level instanceof ServerLevel cast)
            cast.getGameRules().set((GameRule<Integer>) BuiltInRegistries.GAME_RULE.getValue(IdentificationNative.convert(id)), value, AvoidInternal.getServer());
        else
            throw new ImproperEnvironment("[World#setGameRule] This method can only be ran on server worlds!");
    }

    @ServerOnly
    @SuppressWarnings("unchecked")
    @Override
    public void setGameRule(Identification id, boolean value) {
        if (this.level instanceof ServerLevel cast)
            cast.getGameRules().set((GameRule<Boolean>) BuiltInRegistries.GAME_RULE.getValue(IdentificationNative.convert(id)), value, AvoidInternal.getServer());
        else
            throw new ImproperEnvironment("[World#setGameRule] This method can only be ran on server worlds!");
    }

    @ApiStatus.Experimental
    @Override
    public void playSeededSound(Entity entity, double x, double y, double z, Identification soundID, SoundCategory category, float volume, float pitch, long seed) {
        this.level.playSeededSound(EntityNative.convert(entity), x, y, z, BuiltInRegistries.SOUND_EVENT.get(IdentificationNative.convert(soundID)).orElseThrow(), SoundCategoryNative.convert(category), volume, pitch, seed);
    }

    @ApiStatus.Experimental
    @Override
    public void playSound(Entity entity, double x, double y, double z, Identification soundID, SoundCategory category, float volume, float pitch) {
        this.level.playSound(EntityNative.convert(entity), x, y, z, BuiltInRegistries.SOUND_EVENT.get(IdentificationNative.convert(soundID)).orElseThrow(), SoundCategoryNative.convert(category), volume, pitch);
    }

    @ApiStatus.Experimental
    @Override
    public void playSeededSound(Entity entity, double x, double y, double z, Identification soundID, SoundCategory category, long seed) {
        this.playSeededSound(entity, x, y, z, soundID, category, 1f, 1f, seed);
    }

    @ApiStatus.Experimental
    @Override
    public void playSound(Entity entity, double x, double y, double z, Identification soundID, SoundCategory category) {
        this.playSound(entity, x, y, z, soundID, category, 1f, 1f);
    }

    @ApiStatus.Experimental
    @Override
    public void playSeededSound(Entity entity, Identification soundID, SoundCategory category, long seed) {
        this.playSeededSound(entity, entity.x(), entity.y(), entity.z(), soundID, category, 1f, 1f, seed);
    }

    @ApiStatus.Experimental
    @Override
    public void playSound(Entity entity, Identification soundID, SoundCategory category) {
        this.playSound(entity, entity.x(), entity.y(), entity.z(), soundID, category, 1f, 1f);
    }

    @Override
    public void spawn(Entity entity) {
        this.level.addFreshEntity(EntityNative.convert(entity));
    }

    @ApiStatus.Experimental
    @Override
    public void spawnParticle(Identification particleID, double x, double y, double z, double r, double g, double b) {
        this.level.addParticle((ParticleOptions) BuiltInRegistries.PARTICLE_TYPE.getValue(IdentificationNative.convert(particleID)), x, y, z, r, g, b);
    }

    @ApiStatus.Experimental
    @Override
    public void spawnParticle(Identification particleID, double x, double y, double z, double r, double g, double b, boolean force, boolean canUpgradeFromMinimal) {
        this.level.addParticle((ParticleOptions) BuiltInRegistries.PARTICLE_TYPE.getValue(IdentificationNative.convert(particleID)), force, canUpgradeFromMinimal, x, y, z, r, g, b);
    }

    @ApiStatus.Experimental
    @Override
    public void spawnParticle(Identification particleID, IVect3 xyz, double r, double g, double b) {
        this.spawnParticle(particleID, xyz.x(), xyz.y(), xyz.z(), r, g, b);
    }

    @ApiStatus.Experimental
    @Override
    public void spawnParticle(Identification particleID, IVect3 xyz, double r, double g, double b, boolean force, boolean canUpgradeFromMinimal) {
        this.spawnParticle(particleID, xyz.x(), xyz.y(), xyz.z(), r, g, b, force, canUpgradeFromMinimal);
    }

    @ClientOnly
    @ApiStatus.Experimental
    @Override
    public void highlight(BlockPos blockPos, Highlight highlight) {
        ClientStuff.highlightstatic(this.level, blockPos, highlight);
    }

    @ClientOnly
    @ApiStatus.Experimental
    @Override
    public void unhighlight(BlockPos blockPos) {
        ClientStuff.unhighlightstatic(blockPos);
    }

    /**
     * <b>NOTE:</b> This always returns {@code false} on MC 26.4 <i>(this information doesn't exist there anymore)</i>.
     */
    @ApiStatus.Experimental
    @Override
    public boolean isDebug() {
        return level.isDebug();
    }

    @ApiStatus.Experimental
    @Override
    public boolean isRaining() {
        return level.isRaining();
    }

    @ApiStatus.Experimental
    @Override
    public boolean isStorm() {
        return level.isThundering();
    }

    @ApiStatus.Experimental
    @Override
    public float getRainLevel(float tickDelta) {
        return level.getRainLevel(tickDelta);
    }

    @ApiStatus.Experimental
    @Override
    public float getThunderLevel(float tickDelta) {
        return level.getThunderLevel(tickDelta);
    }
}
