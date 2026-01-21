package net.kastiel_cjelly.modern_vampirism.events;

import java.util.List;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.MinecraftServer;

public class DecreaseCooldownHandler extends ForEachPlayer {
   private static final List<String> PATH = List.of("powers", "active", "cooldown");

   @Override
   protected void doAction(MinecraftServer server, ServerPlayerEntity player) {
      NbtCompound plData = ((IEntityDataSaver)player).getPersistentData();
      int cd = plData.getCompound("powers").getCompound("active").getInt("cooldown");
      VampireDataHelper.putCompoundInt(plData, PATH, Math.max(0, cd - 1));
   }
}
