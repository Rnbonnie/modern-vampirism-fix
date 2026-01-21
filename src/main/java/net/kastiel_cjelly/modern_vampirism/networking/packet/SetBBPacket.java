package net.kastiel_cjelly.modern_vampirism.networking.packet;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.minecraft.class_238;
import net.minecraft.class_2540;
import net.minecraft.class_310;
import net.minecraft.class_3222;
import net.minecraft.class_634;

public class SetBBPacket {
   public static void receive(class_310 client, class_634 handler, class_2540 buf, PacketSender sender) {
      if (client.field_1724 != null) {
         int[] data = buf.method_10787();
         client.field_1724.method_5857(new class_238(-1.0 / data[0], 0.0, -1.0 / data[1], 1.0 / data[2], 2.0 / data[3], 1.0 / data[4]));
      }
   }

   public static void setBB(class_3222 player, int[] sizes) {
      player.method_5857(new class_238(-1.0 / sizes[0], 0.0, -1.0 / sizes[1], 1.0 / sizes[2], 2.0 / sizes[3], 1.0 / sizes[4]));
      ServerPlayNetworking.send(player, MVMessages.SET_BB_ID, PacketByteBufs.create().method_10806(sizes));
   }
}
