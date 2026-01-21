package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class BatHitboxMixin {
   @Inject(method = "getDimensions", at = @At("HEAD"), cancellable = true)
   public void getDims(EntityPose pose, CallbackInfoReturnable<EntityDimensions> cir) {
      if (((IEntityDataSaver)this).getPersistentData().getBoolean("isBat")) {
         cir.setReturnValue(new EntityDimensions(0.4F, 0.8F, true));
      }
   }

   @Inject(method = "getActiveEyeHeight", at = @At("HEAD"), cancellable = true)
   public void getSeeHeigth(EntityPose pose, EntityDimensions dimensions, CallbackInfoReturnable<Float> cir) {
      if (((IEntityDataSaver)this).getPersistentData().getBoolean("isBat")) {
         cir.setReturnValue(0.6F);
      }
   }
}
