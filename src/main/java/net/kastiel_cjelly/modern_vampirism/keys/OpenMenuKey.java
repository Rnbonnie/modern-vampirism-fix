package net.kastiel_cjelly.modern_vampirism.keys;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.kastiel_cjelly.modern_vampirism.gui.VampireUpgradeScreen;
import net.minecraft.client.MinecraftClient;

public class OpenMenuKey implements EndTick {
   public void onEndTick(MinecraftClient client) {
      if (client.player != null) {
         if (VampireKeyHandler.openMenu.wasPressed()) {
            client.setScreen(new VampireUpgradeScreen());
         }
      }
   }
}
