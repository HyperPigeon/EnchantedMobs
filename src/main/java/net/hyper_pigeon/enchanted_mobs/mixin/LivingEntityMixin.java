package net.hyper_pigeon.enchanted_mobs.mixin;

import net.hyper_pigeon.enchanted_mobs.mob_enchantment.MobEnchantmentHelper;
import net.hyper_pigeon.enchanted_mobs.mob_enchantment.callback.TickCallback;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {
    public LivingEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(method = "tick", at = @At("TAIL"), cancellable = true)
    private void applyPassiveAbilities(CallbackInfo ci) {
        if (!level().isClientSide() && this.getType() != EntityTypes.PLAYER && MobEnchantmentHelper.isEnchantedMob(this)) {
            InteractionResult result = TickCallback.TICK.invoker().tick((ServerLevel) this.level(), (LivingEntity) (Object) (this));
            if (result == InteractionResult.FAIL) {
                ci.cancel();
            }
        }
    }
}
