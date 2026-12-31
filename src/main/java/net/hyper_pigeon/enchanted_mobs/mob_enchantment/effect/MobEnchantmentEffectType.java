package net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect;

import com.mojang.serialization.MapCodec;

public record MobEnchantmentEffectType<E extends MobEnchantmentEffect>(MapCodec<E> codec) {
}

