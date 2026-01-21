package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.StaticBatContainer;
import net.minecraft.class_1007;
import net.minecraft.class_1420;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_591;
import net.minecraft.class_742;
import net.minecraft.class_922;
import net.minecraft.class_5617.class_5618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1007.class)
@Environment(EnvType.CLIENT)
public abstract class PlayerEntityRendererMixin extends class_922<class_742, class_591<class_742>> {
   @Shadow
   protected abstract void method_4213(class_742 var1, class_2561 var2, class_4587 var3, class_4597 var4, int var5);

   public PlayerEntityRendererMixin(class_5618 ctx, class_591<class_742> model, float shadowRadius) {
      super(ctx, model, shadowRadius);
   }

   @Inject(
      at = @At("HEAD"),
      method = "render(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      cancellable = true
   )
   public void render(class_742 player, float f, float g, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i, CallbackInfo ci) {
      if (class_310.method_1551() != null) {
         class_1420 entity = StaticBatContainer.bat;
         if (entity != null) {
            if (((IEntityDataSaver)player).getPersistentData().method_10577("isBat")) {
               entity.method_33574(player.method_19538());
               entity.field_6220 = player.field_6220;
               entity.field_6259 = player.field_6259;
               entity.field_6283 = player.field_6283;
               entity.field_6241 = player.field_6241;
               entity.field_6004 = player.field_6004 / 10.0F;
               entity.method_36457(player.method_36455());
               entity.field_6252 = player.field_6252;
               entity.field_6279 = player.field_6279;
               entity.field_6251 = player.field_6251;
               entity.field_6012 = player.field_6012;
               class_310.method_1551().method_1561().method_3953(entity).method_3936(entity, f, g, matrixStack, vertexConsumerProvider, i);
               this.method_4213(player, player.method_5476(), matrixStack, vertexConsumerProvider, i);
               ci.cancel();
            }
         }
      }
   }
}
