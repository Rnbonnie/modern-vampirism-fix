package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.kastiel_cjelly.modern_vampirism.tags.MVItemTags;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_7695;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1792.class)
public abstract class VampireFoodMixin implements class_7695, class_1935, FabricItem {
   @Shadow
   public abstract boolean method_19263();

   @Inject(at = @At("HEAD"), method = "use", cancellable = true)
   public void use(class_1937 world, class_1657 user, class_1268 hand, CallbackInfoReturnable<class_1271<class_1799>> cir) {
      if (((IEntityDataSaver)user).getPersistentData().method_10550("clan") != 0) {
         if (this.method_19263()) {
            class_1799 itemStack = user.method_5998(hand);
            if (!itemStack.method_31573(MVItemTags.VAMPIRE_EDIBLE)) {
               cir.setReturnValue(class_1271.method_22430(itemStack));
            }
         }
      }
   }
}
