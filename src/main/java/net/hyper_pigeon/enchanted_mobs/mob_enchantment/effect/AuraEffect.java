package net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantmentInstance;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsEffectTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Objects;

public record AuraEffect(List<MobEnchantmentEffect.EnchantmentEntityEffectEntry> modifiers, int range, int cooldown, ParticleOptions particleOptions) implements MobEnchantmentEffect {
    private static final int PARTICLE_INTERVAL = 5;

    public static final MapCodec<AuraEffect> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            MobEnchantmentEffect.EnchantmentEntityEffectEntry.CODEC.listOf().fieldOf("modifiers").forGetter(AuraEffect::modifiers),
            Codec.INT.fieldOf("range").forGetter(AuraEffect::range),
            ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("cooldown", 0).forGetter(AuraEffect::cooldown),
            ParticleTypes.CODEC.fieldOf("particle").forGetter(AuraEffect::particleOptions)
    ).apply(instance, AuraEffect::new));


    @Override
    public MobEnchantmentEffectType<?> type() {
        return EnchantedMobsEffectTypes.AURA_EFFECT;
    }

    @Override
    public void tick(ServerLevel serverLevel, Mob mob, MobEnchantmentInstance mobEnchantmentInstance){
        if((mob.getId() + serverLevel.getGameTime()) % Math.max(1, cooldown) == 0) {
            AABB bb = mob.getBoundingBox().inflate(range,0,range);
            List<Entity> targets = serverLevel.getEntities(
                    mob,
                    bb,
                    entity -> canTarget(mob, entity)
            );
            for(Entity target : targets) {
                for(MobEnchantmentEffect.EnchantmentEntityEffectEntry entry: modifiers) {
                    int level = entry.level();
                    EnchantmentEntityEffect effect = entry.effect();
                    Vec3 pos = new Vec3(target.getX(), target.getY(), target.getZ());
                    effect.apply(serverLevel,level, enchantedItemInUse(mob), target, pos);
                }
            }
        }

        if((mob.getId() + serverLevel.getGameTime()) % 5 == 0) {
            spawnParticlesInCircle(serverLevel, mob.getBlockPosBelowThatAffectsMyMovement(), range, particleOptions);
        }

    }

    private static boolean canTarget(Mob mob, Entity target) {
        if (!(target instanceof LivingEntity livingEntity)
                || !livingEntity.isAlive()
                || livingEntity.isSpectator()
                || livingEntity instanceof ServerPlayer serverPlayer && serverPlayer.isCreative()) {
            return false;
        }

        if(Objects.equals(mob.getTarget(), target) || Objects.equals(mob.getLastAttacker(), target)){
            return true;
        }

        if (mob instanceof NeutralMob neutral
                && neutral.getPersistentAngerTarget() != null
                && Objects.equals(neutral.getPersistentAngerTarget().getUUID(), target.getUUID())) {
            return true;
        }

        Brain<?> brain = mob.getBrain();

        return isBrainTarget(brain, target) || isGoalTarget(mob, target);

    }

    private static boolean isGoalTarget(Mob mob, Entity target){
        return mob.targetSelector.getAvailableGoals().stream()
                .map(WrappedGoal::getGoal)
                .filter(NearestAttackableTargetGoal.class::isInstance)
                .map(NearestAttackableTargetGoal.class::cast)
                .anyMatch(goal -> goal.targetType.isInstance(target));
    }

    private static boolean isBrainTarget(Brain<?> brain, Entity target) {
        if (brain.getMemory(MemoryModuleType.ATTACK_TARGET).map(t -> t == target).orElse(false)) {
            return true;
        }

        if (brain.getMemory(MemoryModuleType.ANGRY_AT).map(uuid -> Objects.equals(uuid, target.getUUID())).orElse(false)) {
            return true;
        }

        if (target instanceof Player && brain.getMemory(MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER).map(p -> Objects.equals(p,target)).orElse(false)) {
            return true;
        }

        return brain.getMemory(MemoryModuleType.NEAREST_VISIBLE_NEMESIS).map(nemesis -> Objects.equals(nemesis, target)).orElse(false);
    }

    public static void spawnParticlesInCircle(
           final ServerLevel level, final BlockPos pos, final double radius, final ParticleOptions particle
    ) {
        Vec3 centerOfBlock = Vec3.atCenterOf(pos);

        for (int i = 0; i < 360; i+=5) {
            double x = centerOfBlock.x + radius*Math.cos(Math.toRadians(i));
            double z = centerOfBlock.z + radius*Math.sin(Math.toRadians(i));
            level.sendParticles(particle, x, centerOfBlock.y+1, z, 1, 0, 0, 0, 0);
        }
    }
}
