package net.kastiel_cjelly.modern_vampirism.events;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;

public class VampireSyncAfterConnection implements Join {
   public void onPlayReady(ClientPlayNetworkHandler handler, PacketSender sender, MinecraftClient client) {
      PacketByteBuf _buf = PacketByteBufs.create();
      ClientPlayNetworking.send(MVMessages.SYNC_DATA_REQUEST_ID, _buf);
   }
}
