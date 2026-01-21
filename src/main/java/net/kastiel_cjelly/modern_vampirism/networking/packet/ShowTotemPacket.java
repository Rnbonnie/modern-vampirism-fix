package net.kastiel_cjelly.modern_vampirism.networking.packet;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.class_1799;
import net.minecraft.class_2540;
import net.minecraft.class_310;
import net.minecraft.class_634;

public class ShowTotemPacket {
   public static void receive(class_310 client, class_634 handler, class_2540 buf, PacketSender sender) {
      class_1799 totem = buf.method_10819();
      client.field_1773.method_3189(totem);
   }
}
