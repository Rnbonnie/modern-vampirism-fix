package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.class_2960;

public class WhispersClan extends AbstractClan {
   public WhispersClan() {
      super(
         class_2960.method_43902("modern_vampirism", "vampirism_totem_whispers"),
         Set.of(VampirePowers.SWIFTNESS, VampirePowers.WITCHCRAFT),
         genClanName("whispers")
      );
   }
}
