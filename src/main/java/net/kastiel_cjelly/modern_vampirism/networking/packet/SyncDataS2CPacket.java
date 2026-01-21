package net.kastiel_cjelly.modern_vampirism.networking.packet;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.client.MinecraftClient;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;

public class SyncDataS2CPacket {
   public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler, PacketByteBuf buf, PacketSender sender) {
      ((IEntityDataSaver)client.player).setPersistentData(buf.readNbt());
   }

   public static void syncData(ServerPlayerEntity player) {
      NbtCompound data = ((IEntityDataSaver)player).getPersistentData();
      PacketByteBuf buf = PacketByteBufs.create();
      buf.writeNbt(data);
      ServerPlayNetworking.send(player, MVMessages.SYNC_DATA_ID, buf);
   }
}
