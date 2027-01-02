package net.hyper_pigeon.enchanted_mobs.mob_enchantment.effect;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantmentInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;

public interface MobEnchantmentEffect {
    public record EnchantmentEntityEffectEntry(int level, EnchantmentEntityEffect effect) {
        public static final Codec<EnchantmentEntityEffectEntry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.INT.fieldOf("level").forGetter(EnchantmentEntityEffectEntry::level),
                EnchantmentEntityEffect.CODEC.fieldOf("effect").forGetter(EnchantmentEntityEffectEntry::effect)
        ).apply(instance, EnchantmentEntityEffectEntry::new));
    }
    MobEnchantmentEffectType<?> type();

    default void apply(ServerLevel serverLevel, Mob mob, MobEnchantmentInstance mobEnchantmentInstance){
    }

    default void remove(ServerLevel serverLevel, Mob mob, MobEnchantmentInstance mobEnchantmentInstance){
    }

    default void tick(ServerLevel serverLevel, Mob mob, MobEnchantmentInstance mobEnchantmentInstance){
    }

    default EnchantedItemInUse enchantedItemInUse(Mob mob){
        return new EnchantedItemInUse(ItemStack.EMPTY, null, mob, item -> { });
    }
}
