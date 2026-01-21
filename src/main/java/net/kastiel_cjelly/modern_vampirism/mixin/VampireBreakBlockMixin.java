package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.block.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class VampireBreakBlockMixin {
   @Inject(at = @At("HEAD"), method = "canHarvest", cancellable = true)
   public void canHarvest(BlockState state, CallbackInfoReturnable<Boolean> info) {
      PlayerEntity pl = (PlayerEntity)(Object)this;
      if (VampirePowers.MIGHTINESS.getLevel(pl) >= 3) {
         info.setReturnValue(Items.IRON_PICKAXE.isSuitableFor(state) || pl.getMainHandStack().isSuitableFor(state) || !state.isToolRequired());
      }
   }
}
