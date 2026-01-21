package net.kastiel_cjelly.modern_vampirism.events;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.StartTick;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.MinecraftServer;

public abstract class ForEachPlayer implements StartTick {
   public void onStartTick(MinecraftServer server) {
      for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
         this.doAction(server, player);
      }
   }

   protected abstract void doAction(MinecraftServer var1, ServerPlayerEntity var2);
}
