package net.kastiel_cjelly.modern_vampirism.networking.packet;

import java.util.Collection;
import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.ModernVampirism;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_640;

public class TellAboutPlayerPacket {
   public static void receive(class_310 client, class_634 handler, class_2540 buf, PacketSender sender) {
      if (client.field_1687 != null) {
         UUID uuid = buf.method_10790();
         class_1657 player = handler.method_2890().method_18470(uuid);
         Collection<class_640> plist = handler.method_2880();
         ModernVampirism.LOGGER.info(uuid.toString());
         if (player == null) {
            ModernVampirism.LOGGER.info("There is no such player: " + uuid.toString());
         } else {
            class_2487 nbt = buf.method_10798();
            ((IEntityDataSaver)player).setPersistentData(nbt);
            ModernVampirism.LOGGER.info(player.method_5477() + " " + nbt.toString());
         }
      }
   }
}
