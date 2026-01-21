package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.class_2960;

public class KnightsClan extends AbstractClan {
   public KnightsClan() {
      super(
         class_2960.method_43902("modern_vampirism", "vampirism_totem_knight"),
         Set.of(VampirePowers.MIGHTINESS, VampirePowers.SWIFTNESS),
         genClanName("knights")
      );
   }
}
