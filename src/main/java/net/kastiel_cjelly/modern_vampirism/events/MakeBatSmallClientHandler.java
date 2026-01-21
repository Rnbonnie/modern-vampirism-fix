package net.kastiel_cjelly.modern_vampirism.events;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.util.math.Box;
import net.minecraft.client.MinecraftClient;

public class MakeBatSmallClientHandler implements EndTick {
   public void onEndTick(MinecraftClient client) {
      if (client.player != null) {
         client.player.setBoundingBox(new Box(-0.2, 0.0, -0.2, 0.2, 0.4, 0.2));
      }
   }
}
