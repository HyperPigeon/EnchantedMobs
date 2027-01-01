package net.hyper_pigeon.enchanted_mobs.registries;

import net.hyper_pigeon.enchanted_mobs.EnchantedMobs;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class EnchantedMobsTagKeys {
    public static final TagKey<EntityType<?>> CAN_BE_ENCHANTED = TagKey.create(Registries.ENTITY_TYPE, EnchantedMobs.id("can_be_enchanted"));
}
