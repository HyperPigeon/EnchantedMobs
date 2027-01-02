package net.hyper_pigeon.enchanted_mobs.mob_enchantment;

import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsRegistries;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.ServerLevelAccessor;

public class MobEnchantmentDispatcher {
    public static void onFinalizeSpawn(Mob mob, ServerLevelAccessor level, EntitySpawnReason spawnReason) {
        tryEnchant(mob, level, spawnReason);
    }

    public static void tryEnchant(Mob mob, ServerLevelAccessor level, EntitySpawnReason spawnReason) {
        if (level.isClientSide() || spawnReason == EntitySpawnReason.CONVERSION || !MobEnchantmentHelper.canBeEnchanted(mob) || MobEnchantmentHelper.isEnchantedMob(mob)) {
            return;
        }

        Holder<MobEnchantment> quick = mob.registryAccess().lookupOrThrow(EnchantedMobsRegistries.MOB_ENCHANTMENT_KEY).get(MobEnchantments.BURNING).get();
        MobEnchantmentHelper.add(mob, quick, MobEnchantmentInstance.Source.SPAWN);
    }
}
