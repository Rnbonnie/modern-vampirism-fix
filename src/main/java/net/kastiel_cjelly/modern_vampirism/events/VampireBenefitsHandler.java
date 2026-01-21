package net.kastiel_cjelly.modern_vampirism.events;

import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public class VampireBenefitsHandler extends ForEachPlayer {
   @Override
   protected void doAction(MinecraftServer server, class_3222 player) {
      if (VampireDataHelper.isVampire(player)) {
         player.method_6092(new class_1293(class_1294.field_5925, 500, 1, false, false, false));
         player.method_6092(new class_1293(class_1294.field_5923, 500, 2, false, false, false));
      }
   }
}
