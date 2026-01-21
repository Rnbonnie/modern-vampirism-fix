package net.kastiel_cjelly.modern_vampirism.networking.packet;

import java.util.Collection;
import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.ModernVampirism;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;

public class TellAboutPlayerPacket {
   public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler, PacketByteBuf buf, PacketSender sender) {
      if (client.world != null) {
         UUID uuid = buf.readUuid();
         PlayerEntity player = handler.getWorld().getPlayerByUuid(uuid);
         Collection<PlayerListEntry> plist = handler.getPlayerList();
         ModernVampirism.LOGGER.info(uuid.toString());
         if (player == null) {
            ModernVampirism.LOGGER.info("There is no such player: " + uuid.toString());
         } else {
            NbtCompound nbt = buf.readNbt();
            ((IEntityDataSaver)player).setPersistentData(nbt);
            ModernVampirism.LOGGER.info(player.getName() + " " + nbt.toString());
         }
      }
   }
}
