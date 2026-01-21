package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1297.class)
@Environment(EnvType.CLIENT)
public class EntityMixin {
   @Inject(method = "getName", at = @At("RETURN"), cancellable = true)
   public void getName(CallbackInfoReturnable<class_2561> cir) {
      class_2561 tweaked = class_2561.method_43470(((class_2561)cir.getReturnValue()).getString()).method_27692(class_124.field_1061);
      if (((IEntityDataSaver)this).getPersistentData().method_10550("clan") != 0) {
         cir.setReturnValue(tweaked);
      }
   }
}
