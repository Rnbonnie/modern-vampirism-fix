package net.kastiel_cjelly.modern_vampirism.mixin;

import java.util.UUID;
import net.kastiel_cjelly.modern_vampirism.effects.MVEffects;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.kastiel_cjelly.modern_vampirism.tags.MVEntityTags;
import net.kastiel_cjelly.modern_vampirism.utils.ISummoned;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.minecraft.entity.Targeter;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobEntity.class)
public abstract class MobMixin extends LivingEntity implements Targeter, ISummoned {
   @Shadow
   @Nullable
   private LivingEntity target;
   private UUID summoner;

   protected MobMixin(EntityType<? extends LivingEntity> entityType, World world) {
      super(entityType, world);
   }

   @Override
   public void setSummoner(LivingEntity summoner) {
      this.summoner = summoner.getUuid();
   }

   @Inject(at = @At("HEAD"), method = "setTarget", cancellable = true)
   public void setTarget(LivingEntity target, CallbackInfo info) {
      if (target != null) {
         if (target instanceof PlayerEntity player && VampirePowers.WITCHCRAFT.getLevel(player) >= 2 && this.getType().isIn(MVEntityTags.UNDEAD)) {
            info.cancel();
         }

         if (this.hasStatusEffect(MVEffects.TRANQUILITY)) {
            info.cancel();
         }

         if (target.getUuid() == this.summoner) {
            info.cancel();
         }

         if (this.getType() == EntityType.VEX && target.getType() == EntityType.VEX) {
            info.cancel();
         }
      }
   }
}
