package net.kastiel_cjelly.modern_vampirism.effects;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.attribute.AttributeContainer;

public class TranquilityEffect extends StatusEffect {
   public TranquilityEffect() {
      super(StatusEffectCategory.NEUTRAL, 15921664);
   }

   public boolean canApplyUpdateEffect(int duration, int amplifier) {
      return true;
   }

   public void onApplied(LivingEntity entity, AttributeContainer attributes, int amplifier) {
      if (entity instanceof MobEntity mob) {
         mob.setTarget(null);
      }
   }
}
