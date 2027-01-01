package net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect;

import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantmentInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;

public interface MobEnchantmentEffect {
    MobEnchantmentEffectType<?> type();

    default void apply(ServerLevel serverLevel, Mob mob, MobEnchantmentInstance mobEnchantmentInstance){
    }

    default void remove(ServerLevel serverLevel, Mob mob, MobEnchantmentInstance mobEnchantmentInstance){
    }

    default void tick(ServerLevel serverLevel, Mob mob, MobEnchantmentInstance mobEnchantmentInstance){
    }
}
