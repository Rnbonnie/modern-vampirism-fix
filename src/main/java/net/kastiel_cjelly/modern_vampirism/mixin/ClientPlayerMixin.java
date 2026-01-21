package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_746.class)
@Environment(EnvType.CLIENT)
public class ClientPlayerMixin {
   @Shadow
   @Final
   protected class_310 field_3937;

   @Inject(at = @At("TAIL"), method = "init")
   void onInit(CallbackInfo ci) {
      if (this.field_3937.field_1724 != null) {
         ClientPlayNetworking.send(MVMessages.GET_PLAYERS_INFO_REQUEST_ID, PacketByteBufs.create());
      }
   }
}
