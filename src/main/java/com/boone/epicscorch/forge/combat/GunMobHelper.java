package com.boone.epicscorch.forge.combat;

import com.boone.epicscorch.config.EpicScorchConfig;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import top.ribs.scguns.item.GunItem;

public final class GunMobHelper {
    private static final double MELEE_RANGE_SQR = 2.5D * 2.5D;

    private GunMobHelper() {
    }

    public static boolean shouldSuppressMelee(Mob mob) {
        if (mob == null || !(mob.getMainHandItem().getItem() instanceof GunItem)) {
            return false;
        }
        if (!EpicScorchConfig.ALLOW_GUNNER_CLOSE_MELEE.get()) {
            return true;
        }
        LivingEntity target = mob.getTarget();
        return target == null || mob.distanceToSqr(target) > MELEE_RANGE_SQR;
    }
}
