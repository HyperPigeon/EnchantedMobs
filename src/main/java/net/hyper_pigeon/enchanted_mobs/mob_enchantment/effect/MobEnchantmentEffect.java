package net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect;

public interface MobEnchantmentEffect {
    MobEnchantmentEffectType<? extends MobEnchantmentEffect> type();
}
