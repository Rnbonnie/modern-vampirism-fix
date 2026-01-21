package net.kastiel_cjelly.modern_vampirism.utils;

import net.minecraft.entity.ai.goal.GoalSelector;

public interface IEntityGoalAccessor {
   GoalSelector getGoalSelector();

   GoalSelector getTargetSelector();
}
