package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.class_2960;

public class GuardiansClan extends AbstractClan {
   public GuardiansClan() {
      super(
         class_2960.method_43902("modern_vampirism", "vampirism_totem_guardians"),
         Set.of(VampirePowers.MIGHTINESS, VampirePowers.WITCHCRAFT),
         genClanName("guardians")
      );
   }
}
