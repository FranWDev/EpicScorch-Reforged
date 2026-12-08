package com.boone.epicscorch.mixins.scg;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import yesman.epicfight.world.capabilities.entitypatch.MobPatch;
import yesman.epicfight.world.entity.ai.goal.TargetChasingGoal;

@Mixin(value = TargetChasingGoal.class, remap = false)
public interface TargetChasingGoalAccessor {
    @Accessor("mobpatch")
    MobPatch<?> epicscorch$getMobPatch();
}
