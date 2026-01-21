package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.util.Identifier;

public class StridersClan extends AbstractClan {
   public StridersClan() {
      super(
         Identifier.of("modern_vampirism", "vampirism_totem_striders"),
         Set.of(VampirePowers.SWIFTNESS, VampirePowers.HIPNOSIS),
         genClanName("striders")
      );
   }
}
