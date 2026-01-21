package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import net.kastiel_cjelly.modern_vampirism.effects.MVEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.server.network.ServerPlayerEntity;

public class Hipnosis extends AbstractPower {
   public Hipnosis() {
      super(Set.of(0, 1, 2));
   }

   @Override
   public String getNbtName() {
      return "hipnosis";
   }

   @Override
   protected List<Consumer<ServerPlayerEntity>> getPassives() {
      return List.of(
         AbstractPower.EMPTY_POWER,
         AbstractPower.EMPTY_POWER,
         AbstractPower.EMPTY_POWER,
         player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.HERO_OF_THE_VILLAGE, 500))
      );
   }

   @Override
   protected List<Consumer<PlayerEntity>> getClientPassives() {
      return List.of(AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT);
   }

   @Override
   public Optional<Consumer<ServerPlayerEntity>> getActive(int index) {
      switch (index) {
         case 1:
            return Optional.of(player -> player.addStatusEffect(new StatusEffectInstance(MVEffects.GOOD_SMELLING, 400)));
         case 2:
            return Optional.of(player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 500, 0, false, false)));
         case 3:
            return Optional.of(
               player -> player.getServerWorld()
                  .getEntitiesByClass(MobEntity.class, Box.of(player.getPos(), 20.0, 20.0, 20.0), mob -> true)
                  .forEach(mob -> mob.addStatusEffect(new StatusEffectInstance(MVEffects.TRANQUILITY, 500)))
            );
         default:
            return super.getActive(index);
      }
   }

   @Override
   public Optional<Integer> getActiveCooldown(int index) {
      switch (index) {
         case 1:
            return Optional.of(500);
         case 2:
            return Optional.of(900);
         case 3:
            return Optional.of(900);
         default:
            return super.getActiveCooldown(index);
      }
   }
}
