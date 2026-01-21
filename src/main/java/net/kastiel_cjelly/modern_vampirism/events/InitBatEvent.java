package net.kastiel_cjelly.modern_vampirism.events;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.utils.StaticBatContainer;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.BatEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;

public class InitBatEvent implements Join {
   public void onPlayReady(ClientPlayNetworkHandler handler, PacketSender sender, MinecraftClient client) {
      StaticBatContainer.bat = (BatEntity)EntityType.BAT.create(client.world);
   }
}
