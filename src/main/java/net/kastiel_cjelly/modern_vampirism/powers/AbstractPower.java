package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;

public abstract class AbstractPower {
   protected static final Consumer<ServerPlayerEntity> EMPTY_POWER = player -> {};
   protected static final Consumer<PlayerEntity> EMPTY_POWER_CLIENT = player -> {};
   public final Set<Integer> activeIndexes;

   protected AbstractPower(Set<Integer> activeIndexes) {
      this.activeIndexes = activeIndexes;
   }

   public Set<Consumer<ServerPlayerEntity>> getPassives(int lvl) {
      return Set.copyOf(this.getPassives().subList(0, lvl));
   }

   public Set<Consumer<PlayerEntity>> getPassivesClient(int lvl) {
      return Set.copyOf(this.getClientPassives().subList(0, lvl));
   }

   public abstract String getNbtName();

   public String getTranslatableName() {
      return "power.modern_vampirism." + this.getNbtName();
   }

   public String getDescription(int level) {
      return "power.description.modern_vampirism." + this.getNbtName() + "_" + (level + 1);
   }

   public boolean isActive(int index) {
      return this.activeIndexes.contains(index);
   }

   public int getLevel(PlayerEntity player) {
      return VampireDataHelper.getPowerLevel(player, this.getNbtName());
   }

   protected abstract List<Consumer<ServerPlayerEntity>> getPassives();

   public Optional<Consumer<ServerPlayerEntity>> getActive(int index) {
      return Optional.empty();
   }

   public Optional<Integer> getActiveCooldown(int index) {
      return Optional.empty();
   }

   protected abstract List<Consumer<PlayerEntity>> getClientPassives();
}
