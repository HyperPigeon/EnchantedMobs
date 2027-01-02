package net.hyper_pigeon.enchanted_mobs.registries;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.hyper_pigeon.enchanted_mobs.EnchantedMobs;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect.AttributeModifiersEffect;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect.AuraEffect;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect.MobEnchantmentEffect;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect.MobEnchantmentEffectType;
import net.minecraft.core.Registry;

public class EnchantedMobsEffectTypes {
    public static final Registry<MobEnchantmentEffectType<?>> MOB_ENCHANTMENT_EFFECT_TYPE_REGISTRY = EnchantedMobsRegistries.MOB_ENCHANTMENT_EFFECT_TYPE_REGISTRY;

    public static final Codec<MobEnchantmentEffect> CODEC =
            MOB_ENCHANTMENT_EFFECT_TYPE_REGISTRY.byNameCodec().dispatch(MobEnchantmentEffect::type, MobEnchantmentEffectType::codec);

    public static final MobEnchantmentEffectType<AttributeModifiersEffect> ATTRIBUTE_MODIFIERS_EFFECT =  register("attribute_modifiers", AttributeModifiersEffect.CODEC);
    public static final MobEnchantmentEffectType<AuraEffect> AURA_EFFECT = register("aura", AuraEffect.CODEC);

    private static <E extends MobEnchantmentEffect> MobEnchantmentEffectType<E> register(String name, MapCodec<E> codec) {
        return Registry.register(MOB_ENCHANTMENT_EFFECT_TYPE_REGISTRY, EnchantedMobs.id(name), new MobEnchantmentEffectType<>(codec));
    }

    public static void init() {
    }
}
