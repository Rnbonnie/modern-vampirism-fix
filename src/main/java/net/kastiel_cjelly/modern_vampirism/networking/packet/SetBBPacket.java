package net.kastiel_cjelly.modern_vampirism.networking.packet;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.minecraft.util.math.Box;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.client.MinecraftClient;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;

public class SetBBPacket {
   public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler, PacketByteBuf buf, PacketSender sender) {
      if (client.player != null) {
         int[] data = buf.readIntArray();
         client.player.setBoundingBox(new Box(-1.0 / data[0], 0.0, -1.0 / data[1], 1.0 / data[2], 2.0 / data[3], 1.0 / data[4]));
      }
   }

   public static void setBB(ServerPlayerEntity player, int[] sizes) {
      player.setBoundingBox(new Box(-1.0 / sizes[0], 0.0, -1.0 / sizes[1], 1.0 / sizes[2], 2.0 / sizes[3], 1.0 / sizes[4]));
      ServerPlayNetworking.send(player, MVMessages.SET_BB_ID, PacketByteBufs.create().writeIntArray(sizes));
   }
}
