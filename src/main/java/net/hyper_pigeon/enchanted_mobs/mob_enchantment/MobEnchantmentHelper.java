package net.hyper_pigeon.enchanted_mobs.mob_enchantment;

import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsDataAttachment;
import net.hyper_pigeon.enchanted_mobs.registries.EnchantedMobsTagKeys;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class MobEnchantmentHelper {
    public static List<MobEnchantmentInstance> get(Entity entity) {
        return entity.getAttachedOrElse(EnchantedMobsDataAttachment.MOB_ENCHANTMENT_ATTACHMENT, List.of());
    }

    public static boolean isEnchantedMob(Entity entity) {
        return !get(entity).isEmpty();
    }

    public static boolean has(Entity entity, Holder<MobEnchantment> enchantment) {
        if(isEnchantedMob(entity)) {
            return get(entity).stream().anyMatch(appliedMobEnchantment -> appliedMobEnchantment.enchantment().equals(enchantment));
        }
        return false;
    }

    public static boolean add(Mob mob, Holder<MobEnchantment> enchantment, MobEnchantmentInstance.Source source) {
        List<MobEnchantmentInstance> currentEnchantments = get(mob);

        for (MobEnchantmentInstance instance : currentEnchantments) {
            Holder<MobEnchantment> other = instance.enchantment();
            boolean duplicate = other.equals(enchantment);

            if (duplicate) {
                return false;
            }
        }

        List<MobEnchantmentInstance> updated = new ArrayList<>(currentEnchantments);
        updated.add(new MobEnchantmentInstance(enchantment, source));
        store(mob, updated);
        return true;
    }

    public static boolean remove(Mob mob, Holder<MobEnchantment> enchantment, MobEnchantmentInstance.Source source) {
        List<MobEnchantmentInstance> updated = new ArrayList<>(get(mob));
        if (!updated.removeIf(enchantmentInstance -> enchantmentInstance.enchantment().equals(enchantment) && enchantmentInstance.source() == source)) {
            return false;
        }

        store(mob, updated);
        return true;
    }

    private static void store(Mob mob, List<MobEnchantmentInstance> updated) {
        List<MobEnchantmentInstance> previous = get(mob);

        if (updated.isEmpty()) {
            mob.removeAttached(EnchantedMobsDataAttachment.MOB_ENCHANTMENT_ATTACHMENT);
        } else {
            mob.setAttached(EnchantedMobsDataAttachment.MOB_ENCHANTMENT_ATTACHMENT, updated);
        }

        if (mob.level() instanceof ServerLevel level) {
            for (MobEnchantmentInstance previousEnchantment : previous) {
                if (!updated.contains(previousEnchantment) && previousEnchantment.enchantment().isBound()) {
                    //remove effects from old enchantments that the mob no longer has (ex. tome link breaks)
                    previousEnchantment.enchantment().value().effects().forEach(effect -> {
                        effect.remove((ServerLevel) mob.level(), mob, previousEnchantment);
                    });
                }
            }

            for (MobEnchantmentInstance updatedEnchantment : updated) {
                if (!previous.contains(updatedEnchantment)) {
                    //apply new effects to mob
                    updatedEnchantment.enchantment().value().effects().forEach(effect -> {
                        effect.apply((ServerLevel) mob.level(), mob, updatedEnchantment);
                    });
                }
            }
        }

       //update mob health and scale
    }

    public static boolean canBeEnchanted(Mob mob){
        return mob.is(EnchantedMobsTagKeys.CAN_BE_ENCHANTED);
    }


}
