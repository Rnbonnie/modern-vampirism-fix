package net.kastiel_cjelly.modern_vampirism.events.powers;

import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.kastiel_cjelly.modern_vampirism.powers.AbstractPower;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class ClientPassiveHandler implements StartTick {
   private final AbstractPower power;

   public ClientPassiveHandler(AbstractPower power) {
      this.power = power;
   }

   public void onStartTick(MinecraftClient client) {
      if (client != null) {
         ClientPlayerEntity player = client.player;
         if (player != null) {
            int lvl = this.power.getLevel(player);

            for (Consumer<PlayerEntity> x : this.power.getPassivesClient(lvl)) {
               x.accept(player);
            }
         }
      }
   }
}
