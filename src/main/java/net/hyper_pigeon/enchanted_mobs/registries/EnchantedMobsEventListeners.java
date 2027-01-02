package net.hyper_pigeon.enchanted_mobs.registries;

import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantmentHelper;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantmentInstance;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.callback.TickCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Mob;

import java.util.List;

public class EnchantedMobsEventListeners {
    public static void init(){
        TickCallback.TICK.register(((serverLevel, livingEntity)  ->
        {
            if (livingEntity instanceof Mob mob) {
                for (MobEnchantmentInstance enchantment : MobEnchantmentHelper.get(mob)) {
                    enchantment.enchantment().value().effects()
                            .forEach(mobEnchantmentEffect -> mobEnchantmentEffect.tick(serverLevel, mob, enchantment));
                }
            }
            return InteractionResult.PASS;
        }));
    }
}
