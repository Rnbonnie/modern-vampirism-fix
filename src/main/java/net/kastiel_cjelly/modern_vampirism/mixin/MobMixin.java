package net.kastiel_cjelly.modern_vampirism.mixin;

import java.util.UUID;
import net.kastiel_cjelly.modern_vampirism.effects.MVEffects;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.kastiel_cjelly.modern_vampirism.tags.MVEntityTags;
import net.kastiel_cjelly.modern_vampirism.utils.ISummoned;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_8152;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1308.class)
public abstract class MobMixin extends class_1309 implements class_8152, ISummoned {
   @Shadow
   @Nullable
   private class_1309 field_6199;
   private UUID summoner;

   protected MobMixin(class_1299<? extends class_1309> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Override
   public void setSummoner(class_1309 summoner) {
      this.summoner = summoner.method_5667();
   }

   @Inject(at = @At("HEAD"), method = "setTarget", cancellable = true)
   public void setTarget(class_1309 target, CallbackInfo info) {
      if (target != null) {
         if (target instanceof class_1657 player && VampirePowers.WITCHCRAFT.getLevel(player) >= 2 && this.method_5864().method_20210(MVEntityTags.UNDEAD)) {
            info.cancel();
         }

         if (this.method_6059(MVEffects.TRANQUILITY)) {
            info.cancel();
         }

         if (target.method_5667() == this.summoner) {
            info.cancel();
         }

         if (this.method_5864() == class_1299.field_6059 && target.method_5864() == class_1299.field_6059) {
            info.cancel();
         }
      }
   }
}
