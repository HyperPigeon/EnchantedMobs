package net.hyper_pigeon.enchanted_mobs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.hyper_pigeon.enchanted_mobs.config.EnchantedMobsConfig;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsDataAttachment;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsEffectTypes;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsEventListeners;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsRegistries;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Paths;

public class EnchantedMobs implements ModInitializer {
    public static final String MOD_NAME = "Enchanted Mobs";
    public static final String MOD_ID = "enchanted_mobs";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static final EnchantedMobsConfig CONFIG = EnchantedMobsConfig.createToml(Paths.get("config"), "", "enchanted_mobs", EnchantedMobsConfig.class);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        EnchantedMobsRegistries.initialize();
        EnchantedMobsEffectTypes.init();
        EnchantedMobsDataAttachment.init();
        EnchantedMobsEventListeners.init();
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            System.out.println("Mob Enchant Count: " + server.registryAccess().lookupOrThrow(EnchantedMobsRegistries.MOB_ENCHANTMENT_KEY).size());
        });
    }
}
