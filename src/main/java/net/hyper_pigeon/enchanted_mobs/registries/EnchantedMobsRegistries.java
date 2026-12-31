package net.hyper_pigeon.enchanted_mobs.registries;

import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.hyper_pigeon.enchanted_mobs.EnchantedMobs;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantment;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public class EnchantedMobsRegistries {

    public static final ResourceKey<Registry<MobEnchantment>> MOB_ENCHANTMENT_REGISTRY =
            ResourceKey.createRegistryKey(EnchantedMobs.id("mob_enchantment_registry"));

    public static void initialize() {
        DynamicRegistries.registerSynced(MOB_ENCHANTMENT_REGISTRY, MobEnchantment.DIRECT_CODEC);
    }
}
