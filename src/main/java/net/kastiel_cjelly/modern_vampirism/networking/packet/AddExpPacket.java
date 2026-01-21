package net.kastiel_cjelly.modern_vampirism.networking.packet;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.class_1657;
import net.minecraft.class_2540;
import net.minecraft.class_3222;
import net.minecraft.class_3244;
import net.minecraft.server.MinecraftServer;

public class AddExpPacket {
   public static void receive(MinecraftServer server, class_3222 player, class_3244 handler, class_2540 buf, PacketSender sender) {
      VampireDataHelper.addExp(player);
   }

   public static void addExp(class_1657 player) {
      class_2540 buf = PacketByteBufs.create();
      ClientPlayNetworking.send(MVMessages.ADD_EXP_ID, buf);
   }
}
