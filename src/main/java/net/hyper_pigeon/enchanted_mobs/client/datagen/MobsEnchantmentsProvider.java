package net.hyper_pigeon.enchanted_mobs.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsRegistries;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class MobsEnchantmentsProvider extends FabricDynamicRegistryProvider {
    public MobsEnchantmentsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        entries.addAll(registries.lookupOrThrow(EnchantedMobsRegistries.MOB_ENCHANTMENT_REGISTRY));
    }

    @Override
    public String getName() {
        return "Mob Enchantments";
    }
}
