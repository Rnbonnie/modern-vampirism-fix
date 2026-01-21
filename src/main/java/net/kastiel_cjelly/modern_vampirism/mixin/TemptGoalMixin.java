package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.effects.MVEffects;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.TemptGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TemptGoal.class)
public class TemptGoalMixin {
   @Inject(at = @At("HEAD"), method = "isTemptedBy", cancellable = true)
   public void isTempedBy(LivingEntity entity, CallbackInfoReturnable<Boolean> info) {
      if (entity.hasStatusEffect(MVEffects.GOOD_SMELLING)) {
         info.setReturnValue(true);
      }
   }
}
