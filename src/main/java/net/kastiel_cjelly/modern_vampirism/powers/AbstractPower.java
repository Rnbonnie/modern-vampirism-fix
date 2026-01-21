package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.class_1657;
import net.minecraft.class_3222;

public abstract class AbstractPower {
   protected static final Consumer<class_3222> EMPTY_POWER = player -> {};
   protected static final Consumer<class_1657> EMPTY_POWER_CLIENT = player -> {};
   public final Set<Integer> activeIndexes;

   protected AbstractPower(Set<Integer> activeIndexes) {
      this.activeIndexes = activeIndexes;
   }

   public Set<Consumer<class_3222>> getPassives(int lvl) {
      return Set.copyOf(this.getPassives().subList(0, lvl));
   }

   public Set<Consumer<class_1657>> getPassivesClient(int lvl) {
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

   public int getLevel(class_1657 player) {
      return VampireDataHelper.getPowerLevel(player, this.getNbtName());
   }

   protected abstract List<Consumer<class_3222>> getPassives();

   public Optional<Consumer<class_3222>> getActive(int index) {
      return Optional.empty();
   }

   public Optional<Integer> getActiveCooldown(int index) {
      return Optional.empty();
   }

   protected abstract List<Consumer<class_1657>> getClientPassives();
}
