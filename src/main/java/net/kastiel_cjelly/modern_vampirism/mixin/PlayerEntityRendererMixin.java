package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.StaticBatContainer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.passive.BatEntity;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
@Environment(EnvType.CLIENT)
public abstract class PlayerEntityRendererMixin extends LivingEntityRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {
   @Shadow
   protected abstract void renderLabelIfPresent(AbstractClientPlayerEntity var1, Text var2, MatrixStack var3, VertexConsumerProvider var4, int var5);

   public PlayerEntityRendererMixin(EntityRendererFactory.Context ctx, PlayerEntityModel<AbstractClientPlayerEntity> model, float shadowRadius) {
      super(ctx, model, shadowRadius);
   }

   @Inject(
      at = @At("HEAD"),
      method = "render(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      cancellable = true
   )
   public void render(AbstractClientPlayerEntity player, float f, float g, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i, CallbackInfo ci) {
      if (MinecraftClient.getInstance() != null) {
         BatEntity entity = StaticBatContainer.bat;
         if (entity != null) {
            if (((IEntityDataSaver)player).getPersistentData().getBoolean("isBat")) {
               entity.setPosition(player.getPos());
               entity.prevBodyYaw = player.prevBodyYaw;
               entity.prevHeadYaw = player.prevHeadYaw;
               entity.bodyYaw = player.bodyYaw;
               entity.headYaw = player.headYaw;
               entity.prevPitch = player.prevPitch / 10.0F;
               entity.setPitch(player.getPitch());
               entity.handSwinging = player.handSwinging;
               entity.handSwingTicks = player.handSwingTicks;
               entity.handSwingProgress = player.handSwingProgress;
               entity.age = player.age;
               MinecraftClient.getInstance().getEntityRenderDispatcher().getRenderer(entity).render(entity, f, g, matrixStack, vertexConsumerProvider, i);
               this.renderLabelIfPresent(player, player.getDisplayName(), matrixStack, vertexConsumerProvider, i);
               ci.cancel();
            }
         }
      }
   }
}
