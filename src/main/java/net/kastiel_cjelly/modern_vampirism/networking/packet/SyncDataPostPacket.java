package net.kastiel_cjelly.modern_vampirism.networking.packet;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.powers.Witchcraft;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.MinecraftServer;

public class SyncDataPostPacket {
   public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler, PacketByteBuf buf, PacketSender sender) {
      ((IEntityDataSaver)player).setPersistentData(buf.readNbt());
      Witchcraft.turnBat(player, ((IEntityDataSaver)player).getPersistentData().getBoolean("isBat"));
   }

   public static void syncData(PlayerEntity player) {
      PacketByteBuf buf = PacketByteBufs.create();
      buf.writeNbt(((IEntityDataSaver)player).getPersistentData());
      ClientPlayNetworking.send(MVMessages.SYNC_DATA_POST_ID, buf);
   }
}
