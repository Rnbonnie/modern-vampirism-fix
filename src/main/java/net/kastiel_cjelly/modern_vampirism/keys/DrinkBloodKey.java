package net.kastiel_cjelly.modern_vampirism.keys;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.minecraft.class_1297;
import net.minecraft.class_310;

public class DrinkBloodKey implements EndTick {
   public void onEndTick(class_310 client) {
      if (VampireKeyHandler.drinkBlood.method_1436()) {
         class_1297 target = client.field_1692;
         if (target == null) {
            return;
         }

         ClientPlayNetworking.send(MVMessages.DRINKING_BLOOD_ID, PacketByteBufs.create().method_10804(target.method_5628()));
      }
   }
}
