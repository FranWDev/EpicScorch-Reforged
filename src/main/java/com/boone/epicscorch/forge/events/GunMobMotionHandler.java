package com.boone.epicscorch.forge.events;

import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityMountEvent;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;
import top.ribs.scguns.item.GunItem;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.HumanoidMobPatch;

@EventBusSubscriber(modid = "epicscorch")
public class GunMobMotionHandler {

    @SubscribeEvent
    public static void onJoinLevel(EntityJoinLevelEvent event) {
        if (!event.getLevel().isClientSide() && event.getEntity() instanceof Mob mob && mob.getMainHandItem().getItem() instanceof GunItem) {
            refreshMotions(mob, 2);
        }
    }

    @SubscribeEvent
    public static void onMount(EntityMountEvent event) {
        if (event.getEntityMounting() instanceof Mob mob && mob.getMainHandItem().getItem() instanceof GunItem) {
            refreshMotions(mob, 1);
        }
    }

    @SubscribeEvent
    public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        if (event.getEntity() instanceof Mob mob
                && event.getSlot() == EquipmentSlot.MAINHAND
                && event.getTo().getItem() instanceof GunItem) {
            refreshMotions(mob, 1);
        }
    }

    private static void refreshMotions(Mob mob, int delayTicks) {
        if (!(mob.level() instanceof ServerLevel level)) {
            return;
        }
        level.getServer().tell(new TickTask(level.getServer().getTickCount() + delayTicks, () -> {
            HumanoidMobPatch<?> patch = EpicFightCapabilities.getEntityPatch(mob, HumanoidMobPatch.class);
            if (patch != null && mob.isAlive()) {
                patch.modifyLivingMotionByCurrentItem(true);
            }
        }));
    }
}
