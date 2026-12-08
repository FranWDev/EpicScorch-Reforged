package com.boone.epicscorch.mixins.scg;

import com.boone.epicscorch.forge.combat.GunMobHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.world.capabilities.entitypatch.MobPatch;
import yesman.epicfight.world.entity.ai.goal.AnimatedAttackGoal;

@Mixin(value = AnimatedAttackGoal.class, remap = false)
public abstract class AnimatedAttackGoalMixin<T extends MobPatch<?>> {

    @Shadow
    protected T mobpatch;

    @Inject(method = {"canUse", "m_8036_"}, at = @At("HEAD"), cancellable = true, remap = false)
    private void epicscorch$noMeleeWithGuns(CallbackInfoReturnable<Boolean> cir) {
        if (GunMobHelper.shouldSuppressMelee(this.mobpatch.getOriginal())) {
            cir.setReturnValue(false);
        }
    }
}
