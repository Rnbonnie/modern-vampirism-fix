package net.kastiel_cjelly.modern_vampirism.events;

import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.MinecraftServer;

public class VampireBenefitsHandler extends ForEachPlayer {
   @Override
   protected void doAction(MinecraftServer server, ServerPlayerEntity player) {
      if (VampireDataHelper.isVampire(player)) {
         player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 500, 1, false, false, false));
         player.addStatusEffect(new StatusEffectInstance(StatusEffects.WATER_BREATHING, 500, 2, false, false, false));
      }
   }
}
