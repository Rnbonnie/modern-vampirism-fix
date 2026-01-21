package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingMixin {
   @Inject(method = "applyDamage", at = @At("HEAD"))
   public void onAttack(DamageSource source, float amount, CallbackInfo ci) {
      if (source.getAttacker() instanceof PlayerEntity player && VampirePowers.WITCHCRAFT.getLevel(player) >= 1) {
         player.heal(amount * 0.1F);
      }
   }
}
