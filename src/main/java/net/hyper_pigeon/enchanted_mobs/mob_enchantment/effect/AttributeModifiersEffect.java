package net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantmentInstance;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsEffectTypes;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

public record AttributeModifiersEffect(List<AttributeEntry> modifiers) implements MobEnchantmentEffect {

    public record AttributeEntry(Holder<Attribute> attribute, AttributeModifier modifier) {
        public static final Codec<AttributeEntry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Attribute.CODEC.fieldOf("attribute").forGetter(AttributeEntry::attribute),
                AttributeModifier.CODEC.fieldOf("modifier").forGetter(AttributeEntry::modifier)
        ).apply(instance, AttributeEntry::new));
    }

    public static final MapCodec<AttributeModifiersEffect> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            AttributeEntry.CODEC.listOf().fieldOf("modifiers").forGetter(AttributeModifiersEffect::modifiers)
    ).apply(instance, AttributeModifiersEffect::new));



    @Override
    public MobEnchantmentEffectType<?> type() {
        return EnchantedMobsEffectTypes.ATTRIBUTE_MODIFIERS_EFFECT;
    }

    @Override
    public void apply(ServerLevel serverLevel, Mob mob, MobEnchantmentInstance mobEnchantmentInstance) {
        for (AttributeEntry entry : this.modifiers) {
            AttributeInstance attribute = mob.getAttribute(entry.attribute());
            AttributeModifier modifier = entry.modifier();
            if (attribute != null && !attribute.hasModifier(modifier.id())) {
                attribute.addTransientModifier(modifier);
            }
        }
    }

    @Override
    public void remove(ServerLevel serverLevel, Mob mob, MobEnchantmentInstance mobEnchantmentInstance) {
        for (AttributeEntry entry : this.modifiers) {
            AttributeInstance attribute = mob.getAttribute(entry.attribute());
            if (attribute != null) {
                attribute.removeModifier(entry.modifier().id());
            }
        }
    }

    @Override
    public void tick(ServerLevel serverLevel, Mob mob, MobEnchantmentInstance mobEnchantmentInstance){
        apply(serverLevel, mob, mobEnchantmentInstance);
    }
}
