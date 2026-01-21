package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.effects.MVEffects;
import net.minecraft.class_1309;
import net.minecraft.class_1391;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1391.class)
public class TemptGoalMixin {
   @Inject(at = @At("HEAD"), method = "isTemptedBy", cancellable = true)
   public void isTempedBy(class_1309 entity, CallbackInfoReturnable<Boolean> info) {
      if (entity.method_6059(MVEffects.GOOD_SMELLING)) {
         info.setReturnValue(true);
      }
   }
}
