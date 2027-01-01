package net.hyper_pigeon.enchanted_mobs.registries;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.hyper_pigeon.enchanted_mobs.EnchantedMobs;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantmentInstance;
import net.minecraft.network.codec.ByteBufCodecs;

import java.util.List;

public class EnchantedMobsDataAttachment {
    public static final AttachmentType<List<MobEnchantmentInstance>> MOB_ENCHANTMENT_ATTACHMENT = AttachmentRegistry.create(
            EnchantedMobs.id("mob_enchantment_attachment"),
            builder -> builder
                    .initializer(List::of)
                    .persistent(MobEnchantmentInstance.CODEC.listOf())
                    .syncWith(MobEnchantmentInstance.STREAM_CODEC.apply(ByteBufCodecs.list()), AttachmentSyncPredicate.all()));

    public static void init() {
    }
}
