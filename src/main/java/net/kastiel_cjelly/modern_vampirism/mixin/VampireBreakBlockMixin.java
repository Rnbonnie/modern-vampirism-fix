package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1657.class)
public abstract class VampireBreakBlockMixin {
   @Inject(at = @At("HEAD"), method = "canHarvest", cancellable = true)
   public void canHarvest(class_2680 state, CallbackInfoReturnable<Boolean> info) {
      class_1657 pl = (class_1657)this;
      if (VampirePowers.MIGHTINESS.getLevel(pl) >= 3) {
         info.setReturnValue(class_1802.field_8403.method_7856(state) || pl.method_6047().method_7951(state) || !state.method_29291());
      }
   }
}
