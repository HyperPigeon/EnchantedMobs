package net.hyper_pigeon.enchanted_mobs.registries;

import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.hyper_pigeon.enchanted_mobs.EnchantedMobs;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantment;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect.MobEnchantmentEffectType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public class EnchantedMobsRegistries {

    public static final ResourceKey<Registry<MobEnchantment>> MOB_ENCHANTMENT_REGISTRY =
            ResourceKey.createRegistryKey(EnchantedMobs.id("mob_enchantment_registry"));

    public static final ResourceKey<Registry<MobEnchantmentEffectType<?>>> MOB_ENCHANTMENT_EFFECT_TYPE =
            ResourceKey.createRegistryKey(EnchantedMobs.id("mob_enchantment_effect_type"));

    public static final Registry<MobEnchantmentEffectType<?>> MOB_ENCHANTMENT_EFFECT_TYPE_REGISTRY =
            FabricRegistryBuilder.create(MOB_ENCHANTMENT_EFFECT_TYPE).buildAndRegister();

    public static void initialize() {
        DynamicRegistries.registerSynced(MOB_ENCHANTMENT_REGISTRY, MobEnchantment.DIRECT_CODEC);
    }
}
