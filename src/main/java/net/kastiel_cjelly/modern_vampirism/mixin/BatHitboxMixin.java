package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_1657;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1657.class)
public abstract class BatHitboxMixin {
   @Inject(method = "getDimensions", at = @At("HEAD"), cancellable = true)
   public void getDims(class_4050 pose, CallbackInfoReturnable<class_4048> cir) {
      if (((IEntityDataSaver)this).getPersistentData().method_10577("isBat")) {
         cir.setReturnValue(new class_4048(0.4F, 0.8F, true));
      }
   }

   @Inject(method = "getActiveEyeHeight", at = @At("HEAD"), cancellable = true)
   public void getSeeHeigth(class_4050 pose, class_4048 dimensions, CallbackInfoReturnable<Float> cir) {
      if (((IEntityDataSaver)this).getPersistentData().method_10577("isBat")) {
         cir.setReturnValue(0.6F);
      }
   }
}
