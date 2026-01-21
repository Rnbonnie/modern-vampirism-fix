package net.kastiel_cjelly.modern_vampirism.networking.packet;

import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kastiel_cjelly.modern_vampirism.ModernVampirism;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.MinecraftServer;

public class GetPlayersInfoRequest {
   public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler, PacketByteBuf buf, PacketSender sender) {
      for (ServerPlayerEntity pl : server.getPlayerManager().getPlayerList()) {
         UUID uuid = pl.getUuid();
         NbtCompound plData = ((IEntityDataSaver)pl).getPersistentData();
         ModernVampirism.LOGGER.info(pl.getName() + ": " + plData.toString());
         PacketByteBuf _buf = PacketByteBufs.create().writeUuid(uuid).writeNbt(plData);
         ServerPlayNetworking.send(player, MVMessages.TELL_ABOUT_PLAYER_ID, _buf);
      }
   }
}
