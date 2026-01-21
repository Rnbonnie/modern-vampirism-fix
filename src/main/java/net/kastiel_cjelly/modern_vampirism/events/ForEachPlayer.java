package net.kastiel_cjelly.modern_vampirism.events;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.StartTick;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public abstract class ForEachPlayer implements StartTick {
   public void onStartTick(MinecraftServer server) {
      for (class_3222 player : server.method_3760().method_14571()) {
         this.doAction(server, player);
      }
   }

   protected abstract void doAction(MinecraftServer var1, class_3222 var2);
}
