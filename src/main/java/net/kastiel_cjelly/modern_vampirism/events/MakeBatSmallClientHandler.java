package net.kastiel_cjelly.modern_vampirism.events;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.class_238;
import net.minecraft.class_310;

public class MakeBatSmallClientHandler implements EndTick {
   public void onEndTick(class_310 client) {
      if (client.field_1724 != null) {
         client.field_1724.method_5857(new class_238(-0.2, 0.0, -0.2, 0.2, 0.4, 0.2));
      }
   }
}
