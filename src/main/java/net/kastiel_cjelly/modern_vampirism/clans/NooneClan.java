package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.minecraft.util.Identifier;

public class NooneClan extends AbstractClan {
   public NooneClan() {
      super(Identifier.of("minecraft", "air"), Set.of(), genClanName("noone"));
   }

   @Override
   public boolean isEmpty() {
      return true;
   }
}
