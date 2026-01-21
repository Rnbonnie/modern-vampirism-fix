package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.utils.IEntityGoalAccessor;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.GoalSelector;
import net.minecraft.world.World;
import net.minecraft.entity.Targeter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(MobEntity.class)
public abstract class MobGoalSelectorMixin extends LivingEntity implements IEntityGoalAccessor, Targeter {
   @Shadow
   protected GoalSelector goalSelector;
   @Shadow
   protected GoalSelector targetSelector;

   protected MobGoalSelectorMixin(EntityType<? extends LivingEntity> entityType, World world) {
      super(entityType, world);
   }

   @Override
   public GoalSelector getGoalSelector() {
      return this.goalSelector;
   }

   @Override
   public GoalSelector getTargetSelector() {
      return this.targetSelector;
   }
}
