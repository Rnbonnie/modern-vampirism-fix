package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.minecraft.class_2960;

public class StridersClan extends AbstractClan {
   public StridersClan() {
      super(
         class_2960.method_43902("modern_vampirism", "vampirism_totem_striders"),
         Set.of(VampirePowers.SWIFTNESS, VampirePowers.HIPNOSIS),
         genClanName("striders")
      );
   }
}
