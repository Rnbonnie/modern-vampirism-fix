package net.kastiel_cjelly.modern_vampirism.config;

import net.minecraft.entity.Entity;

public class BloodTasteConfig {
   public static int getFoodDelta(Entity victim) {
      return 2;
   }

   public static int getSaturation(Entity victim) {
      return 5;
   }
}
