package net.kastiel_cjelly.modern_vampirism.keys;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.minecraft.client.MinecraftClient;

public class UsePowerKey implements EndTick {
   public void onEndTick(MinecraftClient client) {
      if (VampireKeyHandler.usePower.wasPressed()) {
         ClientPlayNetworking.send(MVMessages.USE_POWER_ID, PacketByteBufs.create());
      }
   }
}
