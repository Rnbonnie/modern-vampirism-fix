package net.kastiel_cjelly.modern_vampirism.effects;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;

public class MVEffects {
   public static final StatusEffect TRANQUILITY = new TranquilityEffect();
   public static final StatusEffect GOOD_SMELLING = new GoodSmellingEffect();

   public static void register() {
      Registry.register(Registries.STATUS_EFFECT, new Identifier("modern_vampirism", "tranquility"), TRANQUILITY);
      Registry.register(Registries.STATUS_EFFECT, new Identifier("modern_vampirism", "good_smelling"), GOOD_SMELLING);
   }
}
