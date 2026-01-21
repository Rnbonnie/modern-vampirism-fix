package net.kastiel_cjelly.modern_vampirism.items;

import net.kastiel_cjelly.modern_vampirism.clans.AbstractClan;
import net.minecraft.item.Item;

public class VampirismTotem extends Item {
   public final AbstractClan clan;

   public VampirismTotem(AbstractClan clan) {
      super(new Item.Settings().maxCount(1));
      this.clan = clan;
   }
}
