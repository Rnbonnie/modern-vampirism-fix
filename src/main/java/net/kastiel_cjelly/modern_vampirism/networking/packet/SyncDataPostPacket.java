package net.kastiel_cjelly.modern_vampirism.networking.packet;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.powers.Witchcraft;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_1657;
import net.minecraft.class_2540;
import net.minecraft.class_3222;
import net.minecraft.class_3244;
import net.minecraft.server.MinecraftServer;

public class SyncDataPostPacket {
   public static void receive(MinecraftServer server, class_3222 player, class_3244 handler, class_2540 buf, PacketSender sender) {
      ((IEntityDataSaver)player).setPersistentData(buf.method_10798());
      Witchcraft.turnBat(player, ((IEntityDataSaver)player).getPersistentData().method_10577("isBat"));
   }

   public static void syncData(class_1657 player) {
      class_2540 buf = PacketByteBufs.create();
      buf.method_10794(((IEntityDataSaver)player).getPersistentData());
      ClientPlayNetworking.send(MVMessages.SYNC_DATA_POST_ID, buf);
   }
}
