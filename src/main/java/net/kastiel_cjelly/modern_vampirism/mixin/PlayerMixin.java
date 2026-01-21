package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_1657;
import net.minecraft.class_1934;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1657.class)
public class PlayerMixin {
   @Inject(method = "isBlockBreakingRestricted", at = @At("HEAD"), cancellable = true)
   public void canNotBreakBlock(class_1937 world, class_2338 pos, class_1934 gameMode, CallbackInfoReturnable<Boolean> cir) {
      if (((IEntityDataSaver)this).getPersistentData().method_10577("isBat")) {
         cir.setReturnValue(true);
      }
   }
}
