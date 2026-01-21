package net.kastiel_cjelly.modern_vampirism.keys;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.kastiel_cjelly.modern_vampirism.items.MVItems;
import net.minecraft.class_310;

public class DebugKey implements EndTick {
   public void onEndTick(class_310 client) {
      if (VampireKeyHandler.debug.method_1436()) {
         client.field_1773.method_3189(MVItems.KNIGHTS_TOTEM.method_7854());
      }
   }
}
