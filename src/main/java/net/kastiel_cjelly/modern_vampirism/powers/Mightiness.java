package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;

public class Mightiness extends AbstractPower {
   public Mightiness() {
      super(Set.of());
   }

   @Override
   public String getNbtName() {
      return "mightiness";
   }

   @Override
   protected List<Consumer<ServerPlayerEntity>> getPassives() {
      return List.of(
         player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 500, 0)),
         player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 500, 1)),
         AbstractPower.EMPTY_POWER,
         player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 500, 2))
      );
   }

   @Override
   protected List<Consumer<PlayerEntity>> getClientPassives() {
      return List.of(AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT);
   }
}
