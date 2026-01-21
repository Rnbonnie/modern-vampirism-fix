package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.Set;
import net.minecraft.class_2960;

public class NooneClan extends AbstractClan {
   public NooneClan() {
      super(class_2960.method_43902("minecraft", "air"), Set.of(), genClanName("noone"));
   }

   @Override
   public boolean isEmpty() {
      return true;
   }
}
