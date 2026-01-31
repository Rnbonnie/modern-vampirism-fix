package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.kastiel_cjelly.modern_vampirism.tags.MVItemTags;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemConvertible;
import net.minecraft.world.World;
import net.minecraft.resource.featuretoggle.ToggleableFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class VampireFoodMixin implements ToggleableFeature, ItemConvertible, FabricItem {
   @Shadow
   public abstract boolean isFood();

   @Inject(at = @At("HEAD"), method = "use", cancellable = true)
   public void use(World world, PlayerEntity user, Hand hand, CallbackInfoReturnable<TypedActionResult<ItemStack>> cir) {
      // Allow eating everything
   }

   @Inject(method = "finishUsing", at = @At("RETURN"))
   public void finishUsing(ItemStack stack, World world, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
      if (user instanceof ServerPlayerEntity player && ((IEntityDataSaver)player).getPersistentData().getInt("clan") != 0) {
         if (this.isFood()) {
            if (stack.isIn(MVItemTags.VAMPIRE_EDIBLE)) {
               player.getHungerManager().add(2, 0.2F);
            } else {
               player.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 200, 1));
               if (world.random.nextFloat() < 0.05F) {
                  player.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 100, 1));
               }

               if (world.random.nextFloat() < 0.1F) {
                  player.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 100, 1));
               }

               if (world.random.nextFloat() < 0.3F) {
                  player.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 100, 1));
               }
            }
         }
      }
   }
}
