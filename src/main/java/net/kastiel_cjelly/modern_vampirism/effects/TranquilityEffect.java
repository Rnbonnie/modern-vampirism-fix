package net.kastiel_cjelly.modern_vampirism.effects;

import net.minecraft.class_1291;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_4081;
import net.minecraft.class_5131;

public class TranquilityEffect extends class_1291 {
   public TranquilityEffect() {
      super(class_4081.field_18273, 15921664);
   }

   public boolean method_5552(int duration, int amplifier) {
      return true;
   }

   public void method_5555(class_1309 entity, class_5131 attributes, int amplifier) {
      if (entity instanceof class_1308 mob) {
         mob.method_5980(null);
      }
   }
}
