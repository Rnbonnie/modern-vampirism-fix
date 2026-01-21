package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.util.Formatting;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
@Environment(EnvType.CLIENT)
public class EntityMixin {
   @Inject(method = "getName", at = @At("RETURN"), cancellable = true)
   public void getName(CallbackInfoReturnable<Text> cir) {
      Text tweaked = Text.literal(((Text)cir.getReturnValue()).getString()).formatted(Formatting.RED);
      if (((IEntityDataSaver)this).getPersistentData().getInt("clan") != 0) {
         cir.setReturnValue(tweaked);
      }
   }
}
