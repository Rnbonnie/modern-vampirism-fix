package net.kastiel_cjelly.modern_vampirism.utils;

import java.util.EnumSet;
import net.minecraft.entity.ai.goal.Goal;

public class TemporalGoal<T extends Goal> extends Goal {
   private final T goal;

   public TemporalGoal(T goal) {
      this.goal = goal;
   }

   public boolean canStart() {
      return this.goal.canStart();
   }

   public boolean shouldContinue() {
      return this.goal.shouldContinue();
   }

   public boolean canStop() {
      return this.goal.canStop();
   }

   public void start() {
      this.goal.start();
   }

   public void stop() {
      this.goal.stop();
   }

   public boolean shouldRunEveryTick() {
      return this.goal.shouldRunEveryTick();
   }

   public void tick() {
      this.goal.tick();
   }

   public void setControls(EnumSet<Goal.Control> controls) {
      this.goal.setControls(controls);
   }

   public String toString() {
      return this.goal.toString();
   }

   public EnumSet<Goal.Control> getControls() {
      return this.goal.getControls();
   }
}
