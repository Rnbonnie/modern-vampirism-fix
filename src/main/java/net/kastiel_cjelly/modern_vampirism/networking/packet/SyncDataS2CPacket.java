package net.kastiel_cjelly.modern_vampirism.networking.packet;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_310;
import net.minecraft.class_3222;
import net.minecraft.class_634;

public class SyncDataS2CPacket {
   public static void receive(class_310 client, class_634 handler, class_2540 buf, PacketSender sender) {
      ((IEntityDataSaver)client.field_1724).setPersistentData(buf.method_10798());
   }

   public static void syncData(class_3222 player) {
      class_2487 data = ((IEntityDataSaver)player).getPersistentData();
      class_2540 buf = PacketByteBufs.create();
      buf.method_10794(data);
      ServerPlayNetworking.send(player, MVMessages.SYNC_DATA_ID, buf);
   }
}
