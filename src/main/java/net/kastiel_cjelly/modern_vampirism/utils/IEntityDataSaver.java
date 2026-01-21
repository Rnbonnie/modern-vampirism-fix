package net.kastiel_cjelly.modern_vampirism.utils;

import net.minecraft.nbt.NbtCompound;

public interface IEntityDataSaver {
   NbtCompound getPersistentData();

   void setPersistentData(NbtCompound var1);
}
