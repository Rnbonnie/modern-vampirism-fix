package net.kastiel_cjelly.modern_vampirism.events;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.minecraft.class_2540;
import net.minecraft.class_310;
import net.minecraft.class_634;

public class VampireSyncAfterConnection implements Join {
   public void onPlayReady(class_634 handler, PacketSender sender, class_310 client) {
      class_2540 _buf = PacketByteBufs.create();
      ClientPlayNetworking.send(MVMessages.SYNC_DATA_REQUEST_ID, _buf);
   }
}
