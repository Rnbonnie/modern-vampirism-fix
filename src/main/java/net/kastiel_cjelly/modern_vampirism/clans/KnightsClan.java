package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.util.Identifier;

public class KnightsClan extends AbstractClan {
   public KnightsClan() {
      super(
         Identifier.of("modern_vampirism", "vampirism_totem_knight"),
         Set.of(VampirePowers.MIGHTINESS, VampirePowers.SWIFTNESS),
         genClanName("knights")
      );
   }
}
