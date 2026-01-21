package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.class_1282;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1309.class)
public class LivingMixin {
   @Inject(method = "applyDamage", at = @At("HEAD"))
   public void onAttack(class_1282 source, float amount, CallbackInfo ci) {
      if (source.method_5529() instanceof class_1657 player && VampirePowers.WITCHCRAFT.getLevel(player) >= 1) {
         player.method_6025(amount * 0.1F);
      }
   }
}
