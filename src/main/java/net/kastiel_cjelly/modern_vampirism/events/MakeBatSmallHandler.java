package net.kastiel_cjelly.modern_vampirism.events;

import net.minecraft.class_238;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public class MakeBatSmallHandler extends ForEachPlayer {
   @Override
   protected void doAction(MinecraftServer server, class_3222 player) {
      player.method_5857(new class_238(-0.2, 0.0, -0.2, 0.2, 0.4, 0.2));
   }
}
