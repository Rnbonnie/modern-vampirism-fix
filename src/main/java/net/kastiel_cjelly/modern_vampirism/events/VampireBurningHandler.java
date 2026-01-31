package net.kastiel_cjelly.modern_vampirism.events;

import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import net.kastiel_cjelly.modern_vampirism.enchantments.MVEnchantments;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.MinecraftServer;

public class VampireBurningHandler extends ForEachPlayer {
   private boolean shouldBurn(ServerPlayerEntity player, IEntityDataSaver plData) {
      return player.getWorld().isSkyVisible(player.getBlockPos())
         && VampireDataHelper.isVampire(player)
         && player.getWorld().isDay()
         && !player.getWorld().isRaining()
         && !player.getWorld().isThundering();
   }

   private boolean hasNoHelmet(ServerPlayerEntity player) {
      return player.getInventory().getArmorStack(3).isEmpty();
   }

   @Override
   protected void doAction(MinecraftServer server, ServerPlayerEntity player) {
      IEntityDataSaver plData = (IEntityDataSaver)player;
      if (this.shouldBurn(player, plData)) {
         if (this.hasNoHelmet(player)) {
            player.setOnFireFor(2);
            return;
         }

         if (player.getInventory().getArmorStack(3).isDamageable()) {
            if (EnchantmentHelper.getLevel(MVEnchantments.SUNSCREEN, player.getInventory().getArmorStack(3)) > 0) {
               return;
            }
            player.getInventory().getArmorStack(3).damage(1, player, x -> {});
         }
      }
   }
}
