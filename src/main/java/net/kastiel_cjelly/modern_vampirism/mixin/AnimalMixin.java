package net.kastiel_cjelly.modern_vampirism.mixin;

import net.minecraft.class_1296;
import net.minecraft.class_1299;
import net.minecraft.class_1391;
import net.minecraft.class_1429;
import net.minecraft.class_1802;
import net.minecraft.class_1856;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1429.class)
public abstract class AnimalMixin extends class_1296 {
   @Inject(at = @At("RETURN"), method = "<init>", cancellable = false)
   public void initGoals(class_1299 entityType, class_1937 world, CallbackInfo ci) {
      this.field_6201.method_6277(0, new class_1391(this, 1.2, class_1856.method_8091(new class_1935[]{class_1802.field_8615}), false));
   }

   protected AnimalMixin(class_1299<? extends class_1296> entityType, class_1937 world) {
      super(entityType, world);
   }
}
