package net.kastiel_cjelly.modern_vampirism.networking.packet;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.powers.Witchcraft;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_2540;
import net.minecraft.class_3222;
import net.minecraft.class_3244;
import net.minecraft.server.MinecraftServer;

public class SyncDataRequestPacket {
   public static void receive(MinecraftServer server, class_3222 player, class_3244 handler, class_2540 buf, PacketSender sender) {
      Witchcraft.turnBat(player, ((IEntityDataSaver)player).getPersistentData().method_10577("isBat"));
      SyncDataS2CPacket.syncData(player);
   }
}
