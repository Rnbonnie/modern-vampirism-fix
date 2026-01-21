package net.kastiel_cjelly.modern_vampirism.events;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.utils.StaticBatContainer;
import net.minecraft.class_1299;
import net.minecraft.class_1420;
import net.minecraft.class_310;
import net.minecraft.class_634;

public class InitBatEvent implements Join {
   public void onPlayReady(class_634 handler, PacketSender sender, class_310 client) {
      StaticBatContainer.bat = (class_1420)class_1299.field_6108.method_5883(client.field_1687);
   }
}
