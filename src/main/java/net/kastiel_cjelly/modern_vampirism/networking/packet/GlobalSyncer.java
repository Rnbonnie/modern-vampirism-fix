package net.kastiel_cjelly.modern_vampirism.networking.packet;

import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.MinecraftServer;

public class GlobalSyncer {
   public static void receive(ServerPlayerEntity player) {
      MinecraftServer server = player.server;
      UUID uuid = player.getUuid();
      PacketByteBuf _buf = PacketByteBufs.create().writeUuid(uuid).writeNbt(((IEntityDataSaver)player).getPersistentData());

      for (ServerPlayerEntity pl : server.getPlayerManager().getPlayerList()) {
         ServerPlayNetworking.send(pl, MVMessages.TELL_ABOUT_PLAYER_ID, _buf);
      }
   }
}
