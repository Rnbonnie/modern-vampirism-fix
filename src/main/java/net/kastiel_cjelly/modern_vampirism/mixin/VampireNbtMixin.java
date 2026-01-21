package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class VampireNbtMixin implements IEntityDataSaver {
   private static String DATA_NAME = "modern_vampirism.data";
   private NbtCompound persistenData;

   @Inject(method = "writeNbt", at = @At("HEAD"))
   public void writeNbt(NbtCompound nbtCompound, CallbackInfoReturnable cbi) {
      if (this.persistenData != null) {
         nbtCompound.put(DATA_NAME, this.persistenData);
      }
   }

   @Inject(method = "readNbt", at = @At("HEAD"))
   public void readNbt(NbtCompound nbtCompound, CallbackInfo cbi) {
      if (nbtCompound.contains(DATA_NAME)) {
         this.persistenData = nbtCompound.getCompound(DATA_NAME);
      }
   }

   @Override
   public NbtCompound getPersistentData() {
      this.persistenData = this.persistenData == null ? new NbtCompound() : this.persistenData;
      return this.persistenData;
   }

   @Override
   public void setPersistentData(NbtCompound data) {
      this.persistenData = data;
   }
}
