package net.hyper_pigeon.enchanted_mobs.mob_enchantment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hyper_pigeon.enchanted_mobs.EnchantedMobs;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect.MobEnchantmentEffect;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsEffectTypes;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsRegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.codec.RegistryCodecs;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.EntityType;

import java.util.List;

public record MobEnchantment(Component description, int weight, HolderSet<EntityType<?>> supportedEntities, List<MobEnchantmentEffect> effects) {
    public static final Codec<MobEnchantment> DIRECT_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ComponentSerialization.CODEC.fieldOf("description").forGetter(MobEnchantment::description),
            ExtraCodecs.POSITIVE_INT.fieldOf("weight").forGetter(MobEnchantment::weight),
            RegistryCodecs.holderSet(Registries.ENTITY_TYPE).fieldOf("supported_entities").forGetter(MobEnchantment::supportedEntities),
            EnchantedMobsEffectTypes.CODEC.listOf().optionalFieldOf("effects", List.of()).forGetter(MobEnchantment::effects)
    ).apply(instance, MobEnchantment::new));

    public static final Codec<Holder<MobEnchantment>> CODEC = RegistryCodecs.holder(EnchantedMobsRegistries.MOB_ENCHANTMENT_REGISTRY);

    public static final StreamCodec<RegistryFriendlyByteBuf, Holder<MobEnchantment>> STREAM_CODEC =
            ByteBufCodecs.holderRegistry(EnchantedMobsRegistries.MOB_ENCHANTMENT_REGISTRY);
}
