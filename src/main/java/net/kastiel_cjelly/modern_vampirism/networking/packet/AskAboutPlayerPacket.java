package net.kastiel_cjelly.modern_vampirism.networking.packet;

import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_3222;
import net.minecraft.class_3244;
import net.minecraft.class_4050;
import net.minecraft.server.MinecraftServer;

public class AskAboutPlayerPacket {
   public static void receive(MinecraftServer server, class_3222 player, class_3244 handler, class_2540 buf, PacketSender sender) {
      UUID uuid = buf.method_10790();
      class_3222 playerAbout = server.method_3760().method_14602(uuid);
      if (playerAbout != null) {
         playerAbout.method_18380(class_4050.field_18081);
         class_2487 plData = ((IEntityDataSaver)playerAbout).getPersistentData();
         class_2540 _buf = PacketByteBufs.create().method_10797(uuid).method_10794(plData);
         ServerPlayNetworking.send(player, MVMessages.TELL_ABOUT_PLAYER_ID, _buf);
      }
   }
}
