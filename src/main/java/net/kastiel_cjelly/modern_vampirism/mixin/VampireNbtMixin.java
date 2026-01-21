package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_1297;
import net.minecraft.class_2487;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1297.class)
public class VampireNbtMixin implements IEntityDataSaver {
   private static String DATA_NAME = "modern_vampirism.data";
   private class_2487 persistenData;

   @Inject(method = "writeNbt", at = @At("HEAD"))
   public void writeNbt(class_2487 nbtCompound, CallbackInfoReturnable cbi) {
      if (this.persistenData != null) {
         nbtCompound.method_10566(DATA_NAME, this.persistenData);
      }
   }

   @Inject(method = "readNbt", at = @At("HEAD"))
   public void readNbt(class_2487 nbtCompound, CallbackInfo cbi) {
      if (nbtCompound.method_10545(DATA_NAME)) {
         this.persistenData = nbtCompound.method_10562(DATA_NAME);
      }
   }

   @Override
   public class_2487 getPersistentData() {
      this.persistenData = this.persistenData == null ? new class_2487() : this.persistenData;
      return this.persistenData;
   }

   @Override
   public void setPersistentData(class_2487 data) {
      this.persistenData = data;
   }
}
