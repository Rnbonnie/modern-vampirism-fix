package net.kastiel_cjelly.modern_vampirism.keys;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.kastiel_cjelly.modern_vampirism.items.MVItems;
import net.minecraft.client.MinecraftClient;

public class DebugKey implements EndTick {
   public void onEndTick(MinecraftClient client) {
      if (VampireKeyHandler.debug.wasPressed()) {
         client.gameRenderer.showFloatingItem(MVItems.KNIGHTS_TOTEM.getDefaultStack());
      }
   }
}
