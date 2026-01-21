package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.kastiel_cjelly.modern_vampirism.tags.MVItemTags;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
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
      if (((IEntityDataSaver)user).getPersistentData().getInt("clan") != 0) {
         if (this.isFood()) {
            ItemStack itemStack = user.getStackInHand(hand);
            if (!itemStack.isIn(MVItemTags.VAMPIRE_EDIBLE)) {
               cir.setReturnValue(TypedActionResult.pass(itemStack));
            }
         }
      }
   }
}
