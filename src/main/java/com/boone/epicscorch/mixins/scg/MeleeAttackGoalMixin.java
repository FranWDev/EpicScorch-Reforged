package com.boone.epicscorch.mixins.scg;

import com.boone.epicscorch.forge.combat.GunMobHelper;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MeleeAttackGoal.class)
public abstract class MeleeAttackGoalMixin {

    @Inject(method = {"canUse", "m_8036_"}, at = @At("HEAD"), cancellable = true, remap = false)
    private void epicscorch$noChasingWithGuns(CallbackInfoReturnable<Boolean> cir) {
        if (this.epicscorch$isSuppressed()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = {"canContinueToUse", "m_8045_"}, at = @At("HEAD"), cancellable = true, remap = false)
    private void epicscorch$stopChasingWithGuns(CallbackInfoReturnable<Boolean> cir) {
        if (this.epicscorch$isSuppressed()) {
            cir.setReturnValue(false);
        }
    }

    private boolean epicscorch$isSuppressed() {
        return (Object) this instanceof TargetChasingGoalAccessor accessor
                && GunMobHelper.shouldSuppressMelee(accessor.epicscorch$getMobPatch().getOriginal());
    }
}
