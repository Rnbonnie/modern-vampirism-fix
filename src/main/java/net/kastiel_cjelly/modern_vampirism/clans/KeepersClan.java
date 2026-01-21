package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.util.Identifier;

public class KeepersClan extends AbstractClan {
   public KeepersClan() {
      super(
         Identifier.of("modern_vampirism", "vampirism_totem_keepers"),
         Set.of(VampirePowers.HIPNOSIS, VampirePowers.WITCHCRAFT),
         genClanName("keepers")
      );
   }
}
