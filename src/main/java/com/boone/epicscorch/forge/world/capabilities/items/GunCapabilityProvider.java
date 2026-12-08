package com.boone.epicscorch.forge.world.capabilities.items;

import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.common.util.NonNullSupplier;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.ribs.scguns.item.GrenadeItem;
import top.ribs.scguns.item.GunItem;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.item.CapabilityItem;

public class GunCapabilityProvider implements ICapabilityProvider, NonNullSupplier<CapabilityItem> {
   private final LazyOptional<CapabilityItem> optional = LazyOptional.of(this);
   private final CapabilityItem capability;

   public GunCapabilityProvider(ItemStack itemStack) {
      Item item = itemStack.getItem();
      String gripType = "UNKNOWN";
      String registryPath = "unknown";

      try {
          ResourceLocation loc = ForgeRegistries.ITEMS.getKey(item);
          if (loc != null) registryPath = loc.getPath().toLowerCase();
      } catch (Exception ignored) {}

      if (item instanceof GunItem gunItem) {
          gripType = gunItem.getModifiedGun(itemStack).getGeneral().getGripType(itemStack).id().getPath().toUpperCase();
      } else {
          if (registryPath.contains("pistol") || registryPath.contains("revolver") || registryPath.contains("spirulida") || registryPath.contains("hand_cannon")) {
              gripType = "ONE_HANDED";
          } else if (registryPath.contains("rifle") || registryPath.contains("musket") || registryPath.contains("carbine") || registryPath.contains("shotgun") || registryPath.contains("blunderbuss") || registryPath.contains("longarm")) {
              gripType = "TWO_HANDED_SHOTGUN";
          } else if (registryPath.contains("bazooka") || registryPath.contains("rocket") || registryPath.contains("launcher") || registryPath.contains("kiln")) {
              gripType = "BAZOOKA";
          } else if (registryPath.contains("minigun") || registryPath.contains("mini_gun") || registryPath.contains("gatling")) {
              gripType = "MINI_GUN";
          } else {
              gripType = "TWO_HANDED_SHOTGUN"; 
          }
      }

      if (registryPath.contains("kiln")) {
          gripType = "BAZOOKA";
      } else if (registryPath.contains("bomb_lance")) {
          gripType = "TWO_HANDED";
      }

      this.capability = switch (gripType) {
         case "ONE_HANDED", "ONE_HANDED_2", "DUAL_WIELD" -> GunCapabilityPresets.PISTOL.apply(item).build();
         case "TWO_HANDED", "TWO_HANDED_SHOTGUN", "TWO_HANDED_SMG", "TWO_HANDED_RELOADABLE" -> GunCapabilityPresets.RIFLE.apply(item).build();
         case "BAZOOKA" -> GunCapabilityPresets.BAZOOKA.apply(item).build();
         case "MINI_GUN", "MINI_GUN_2", "MINI_GUN_3", "MINI_GUN_4", "MINI_GUN_5" -> GunCapabilityPresets.MINI_GUN.apply(item).build();
         default -> {
             if (item instanceof GrenadeItem grenadeItem) {
                 yield GunCapabilityPresets.GRENADE.apply(grenadeItem).build();
             }
             yield GunCapabilityPresets.RIFLE.apply(item).build();
         }
      };
   }

   @NotNull
   @Override
   public <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
      return cap == EpicFightCapabilities.CAPABILITY_ITEM ? this.optional.cast() : LazyOptional.empty();
   }

   @NotNull
   @Override
   public CapabilityItem get() {
      return this.capability;
   }

   public boolean hasCapability() {
      return this.capability != null;
   }
}
