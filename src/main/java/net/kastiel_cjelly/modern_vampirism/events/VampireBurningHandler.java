package net.kastiel_cjelly.modern_vampirism.events;

import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public class VampireBurningHandler extends ForEachPlayer {
   private boolean shouldBurn(class_3222 player, IEntityDataSaver plData) {
      return player.method_37908().method_8311(player.method_24515())
         && VampireDataHelper.isVampire(player)
         && player.method_37908().method_8530()
         && !player.method_37908().method_8419()
         && !player.method_37908().method_8546();
   }

   private boolean hasNoHelmet(class_3222 player) {
      return player.method_31548().method_7372(3).method_7960();
   }

   @Override
   protected void doAction(MinecraftServer server, class_3222 player) {
      IEntityDataSaver plData = (IEntityDataSaver)player;
      if (this.shouldBurn(player, plData)) {
         if (this.hasNoHelmet(player)) {
            player.method_5639(2);
            return;
         }

         if (player.method_31548().method_7372(3).method_7963()) {
            player.method_31548().method_7372(3).method_7956(1, player, x -> {});
         }
      }
   }
}
