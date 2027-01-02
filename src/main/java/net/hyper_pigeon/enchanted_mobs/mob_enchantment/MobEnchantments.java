package net.hyper_pigeon.enchanted_mobs.mob_enchantment;

import net.hyper_pigeon.enchanted_mobs.EnchantedMobs;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect.AttributeModifiersEffect;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect.AuraEffect;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect.MobEnchantmentEffect;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsRegistries;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsTagKeys;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.Ignite;

import java.util.List;

public class MobEnchantments {

    public final static ResourceKey<MobEnchantment> QUICK = ResourceKey.create(EnchantedMobsRegistries.MOB_ENCHANTMENT_KEY, EnchantedMobs.id("quick"));
    public final static ResourceKey<MobEnchantment> BURNING = ResourceKey.create(EnchantedMobsRegistries.MOB_ENCHANTMENT_KEY, EnchantedMobs.id("burning"));

    public static void bootstrap(final BootstrapContext<MobEnchantment> context) {
        register(context, QUICK, EnchantedMobsTagKeys.CAN_BE_ENCHANTED, 10, new AttributeModifiersEffect(List.of(new AttributeModifiersEffect.AttributeEntry(Attributes.MOVEMENT_SPEED,
                new AttributeModifier(EnchantedMobs.id("quick"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)))));
        register(context, BURNING, EnchantedMobsTagKeys.CAN_BE_ENCHANTED, 10,
                new AuraEffect(List.of(new MobEnchantmentEffect.EnchantmentEntityEffectEntry(1, new Ignite(LevelBasedValue.perLevel(4.0F)))),
                        3, 0, ParticleTypes.COPPER_FIRE_FLAME));
    }

    private static void register(BootstrapContext<MobEnchantment> context, ResourceKey<MobEnchantment> key, TagKey<EntityType<?>> supportedEntities, int weight, MobEnchantmentEffect... effects) {
        context.register(key, new MobEnchantment(Component.translatable(translationKey(key)), weight, context.lookup(Registries.ENTITY_TYPE).getOrThrow(supportedEntities), List.of(effects)));
    }

    public static String translationKey(ResourceKey<MobEnchantment> key) {
        return "mob_enchantment." + key.identifier().getNamespace() + "." + key.identifier().getPath();
    }
}
