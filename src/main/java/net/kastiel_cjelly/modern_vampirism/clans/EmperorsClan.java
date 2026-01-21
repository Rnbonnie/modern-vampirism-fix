package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.util.Identifier;

public class EmperorsClan extends AbstractClan {
   public EmperorsClan() {
      super(
         Identifier.of("modern_vampirism", "vampirism_totem_emperors"),
         Set.of(VampirePowers.MIGHTINESS, VampirePowers.HIPNOSIS),
         genClanName("emperors")
      );
   }
}
