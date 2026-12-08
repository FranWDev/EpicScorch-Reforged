package com.boone.epicscorch.mixins.scg;

import com.boone.epicscorch.forge.combat.GunMobHelper;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.world.entity.ai.goal.TargetChasingGoal;

@Mixin(value = MeleeAttackGoal.class, remap = false)
public abstract class MeleeAttackGoalMixin {

    @Shadow
    @Final
    protected PathfinderMob mob;

    @Inject(method = "canUse", at = @At("HEAD"), cancellable = true, remap = false)
    private void epicscorch$noChasingWithGuns(CallbackInfoReturnable<Boolean> cir) {
        if (this.epicscorch$isSuppressed()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "canContinueToUse", at = @At("HEAD"), cancellable = true, remap = false)
    private void epicscorch$stopChasingWithGuns(CallbackInfoReturnable<Boolean> cir) {
        if (this.epicscorch$isSuppressed()) {
            cir.setReturnValue(false);
        }
    }

    private boolean epicscorch$isSuppressed() {
        return (Object) this instanceof TargetChasingGoal && GunMobHelper.shouldSuppressMelee(this.mob);
    }
}
