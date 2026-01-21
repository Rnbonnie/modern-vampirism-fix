package net.kastiel_cjelly.modern_vampirism.networking.packet;

import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_2540;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public class GlobalSyncer {
   public static void receive(class_3222 player) {
      MinecraftServer server = player.field_13995;
      UUID uuid = player.method_5667();
      class_2540 _buf = PacketByteBufs.create().method_10797(uuid).method_10794(((IEntityDataSaver)player).getPersistentData());

      for (class_3222 pl : server.method_3760().method_14571()) {
         ServerPlayNetworking.send(pl, MVMessages.TELL_ABOUT_PLAYER_ID, _buf);
      }
   }
}
