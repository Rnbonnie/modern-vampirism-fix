package net.kastiel_cjelly.modern_vampirism.mixin;

import net.kastiel_cjelly.modern_vampirism.utils.IEntityGoalAccessor;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1355;
import net.minecraft.class_1937;
import net.minecraft.class_8152;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(class_1308.class)
public abstract class MobGoalSelectorMixin extends class_1309 implements IEntityGoalAccessor, class_8152 {
   @Shadow
   protected class_1355 field_6201;
   @Shadow
   protected class_1355 field_6185;

   protected MobGoalSelectorMixin(class_1299<? extends class_1309> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Override
   public class_1355 getGoalSelector() {
      return this.field_6201;
   }

   @Override
   public class_1355 getTargetSelector() {
      return this.field_6185;
   }
}
