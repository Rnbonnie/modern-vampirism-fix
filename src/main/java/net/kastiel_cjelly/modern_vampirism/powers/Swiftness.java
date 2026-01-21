package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;

public class Swiftness extends AbstractPower {
   public Swiftness() {
      super(Set.of());
   }

   @Override
   public String getNbtName() {
      return "swiftness";
   }

   @Override
   protected List<Consumer<ServerPlayerEntity>> getPassives() {
      return List.of(
         player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 500, 1, false, false, false)),
         player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.HASTE, 500, 0, false, false, false)),
         AbstractPower.EMPTY_POWER,
         player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 500, 3, false, false, false))
      );
   }

   @Override
   protected List<Consumer<PlayerEntity>> getClientPassives() {
      return List.of(AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, player -> player.setStepHeight(2.5F), AbstractPower.EMPTY_POWER_CLIENT);
   }
}
