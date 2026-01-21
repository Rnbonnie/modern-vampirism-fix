package net.kastiel_cjelly.modern_vampirism.mixin;

import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.TemptGoal;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.item.ItemConvertible;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnimalEntity.class)
public abstract class AnimalMixin extends PassiveEntity {
   @Inject(at = @At("RETURN"), method = "<init>", cancellable = false)
   public void initGoals(EntityType entityType, World world, CallbackInfo ci) {
      this.goalSelector.add(0, new TemptGoal(this, 1.2, Ingredient.ofItems(new ItemConvertible[]{Items.STRUCTURE_VOID}), false));
   }

   protected AnimalMixin(EntityType<? extends PassiveEntity> entityType, World world) {
      super(entityType, world);
   }
}
