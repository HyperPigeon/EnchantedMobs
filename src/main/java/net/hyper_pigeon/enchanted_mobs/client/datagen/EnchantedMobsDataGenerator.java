package net.hyper_pigeon.enchanted_mobs.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantments;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsRegistries;
import net.minecraft.core.RegistrySetBuilder;

public class EnchantedMobsDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(MobsEnchantmentsProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(EnchantedMobsRegistries.MOB_ENCHANTMENT_KEY, MobEnchantments::bootstrap);
    }
}
