package net.kastiel_cjelly.modern_vampirism.events;

import java.util.List;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.class_2487;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public class DecreaseCooldownHandler extends ForEachPlayer {
   private static final List<String> PATH = List.of("powers", "active", "cooldown");

   @Override
   protected void doAction(MinecraftServer server, class_3222 player) {
      class_2487 plData = ((IEntityDataSaver)player).getPersistentData();
      int cd = plData.method_10562("powers").method_10562("active").method_10550("cooldown");
      VampireDataHelper.putCompoundInt(plData, PATH, Math.max(0, cd - 1));
   }
}
