package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
@Environment(EnvType.CLIENT)
public class ClientPlayerMixin {
   @Shadow
   @Final
   protected MinecraftClient client;

   @Inject(at = @At("TAIL"), method = "init")
   void onInit(CallbackInfo ci) {
      if (this.client.player != null) {
         ClientPlayNetworking.send(MVMessages.GET_PLAYERS_INFO_REQUEST_ID, PacketByteBufs.create());
      }
   }
}
