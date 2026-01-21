package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.util.Identifier;

public class WhispersClan extends AbstractClan {
   public WhispersClan() {
      super(
         Identifier.of("modern_vampirism", "vampirism_totem_whispers"),
         Set.of(VampirePowers.SWIFTNESS, VampirePowers.WITCHCRAFT),
         genClanName("whispers")
      );
   }
}
