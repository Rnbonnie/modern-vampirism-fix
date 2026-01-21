package net.kastiel_cjelly.modern_vampirism.events;

import net.minecraft.util.math.Box;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.MinecraftServer;

public class MakeBatSmallHandler extends ForEachPlayer {
   @Override
   protected void doAction(MinecraftServer server, ServerPlayerEntity player) {
      player.setBoundingBox(new Box(-0.2, 0.0, -0.2, 0.2, 0.4, 0.2));
   }
}
