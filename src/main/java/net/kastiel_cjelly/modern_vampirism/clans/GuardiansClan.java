package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.util.Identifier;

public class GuardiansClan extends AbstractClan {
   public GuardiansClan() {
      super(
         Identifier.of("modern_vampirism", "vampirism_totem_guardians"),
         Set.of(VampirePowers.MIGHTINESS, VampirePowers.WITCHCRAFT),
         genClanName("guardians")
      );
   }
}
