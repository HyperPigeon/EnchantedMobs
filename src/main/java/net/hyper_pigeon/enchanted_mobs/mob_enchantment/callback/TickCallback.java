package net.hyper_pigeon.enchanted_mobs.mob_enchantment.callback;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;

public interface TickCallback {

    Event<TickCallback> TICK = EventFactory.createArrayBacked(TickCallback.class,
            (listeners) -> (serverLevel, mobEntity) -> {
                for (TickCallback listener : listeners) {
                    InteractionResult result = listener.tick(serverLevel, mobEntity);

                    if (result != InteractionResult.PASS) {
                        return result;
                    }
                }

                return InteractionResult.PASS;
            }
    );

    InteractionResult tick(ServerLevel serverLevel, LivingEntity livingEntity);
}
