package net.kastiel_cjelly.modern_vampirism.keys;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.kastiel_cjelly.modern_vampirism.gui.VampireUpgradeScreen;
import net.minecraft.class_310;

public class OpenMenuKey implements EndTick {
   public void onEndTick(class_310 client) {
      if (client.field_1724 != null) {
         if (VampireKeyHandler.openMenu.method_1436()) {
            client.method_1507(new VampireUpgradeScreen());
         }
      }
   }
}
