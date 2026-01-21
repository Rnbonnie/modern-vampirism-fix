package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class VampirePowers {
   public static final AbstractPower SWIFTNESS = new Swiftness();
   public static final AbstractPower MIGHTINESS = new Mightiness();
   public static final AbstractPower HIPNOSIS = new Hipnosis();
   public static final AbstractPower WITCHCRAFT = new Witchcraft();
   private static final Map<String, AbstractPower> POWERS = new HashMap<>();

   public static void register() {
      register(SWIFTNESS);
      register(MIGHTINESS);
      register(HIPNOSIS);
      register(WITCHCRAFT);
   }

   private static void register(AbstractPower power) {
      POWERS.put(power.getNbtName(), power);
   }

   public static Optional<AbstractPower> get(String id) {
      return POWERS.containsKey(id) ? Optional.of(POWERS.get(id)) : Optional.empty();
   }
}
