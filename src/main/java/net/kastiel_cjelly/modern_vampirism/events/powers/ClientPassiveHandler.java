package net.kastiel_cjelly.modern_vampirism.events.powers;

import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.kastiel_cjelly.modern_vampirism.powers.AbstractPower;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_746;

public class ClientPassiveHandler implements StartTick {
   private final AbstractPower power;

   public ClientPassiveHandler(AbstractPower power) {
      this.power = power;
   }

   public void onStartTick(class_310 client) {
      if (client != null) {
         class_746 player = client.field_1724;
         if (player != null) {
            int lvl = this.power.getLevel(player);

            for (Consumer<class_1657> x : this.power.getPassivesClient(lvl)) {
               x.accept(player);
            }
         }
      }
   }
}
