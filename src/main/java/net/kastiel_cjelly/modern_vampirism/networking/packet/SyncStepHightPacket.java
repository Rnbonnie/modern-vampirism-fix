package net.kastiel_cjelly.modern_vampirism.networking.packet;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.class_2540;
import net.minecraft.class_310;
import net.minecraft.class_634;

public class SyncStepHightPacket {
   public static void receive(class_310 client, class_634 handler, class_2540 buf, PacketSender sender) {
      client.field_1724.method_49477(2.1F);
   }
}
