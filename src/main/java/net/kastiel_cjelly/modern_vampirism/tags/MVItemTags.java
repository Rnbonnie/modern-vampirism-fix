package net.kastiel_cjelly.modern_vampirism.tags;

import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.registry.RegistryKeys;

public class MVItemTags {
   public static final TagKey<Item> VAMPIRE_EDIBLE = TagKey.of(
      RegistryKeys.ITEM, new Identifier("modern_vampirism", "vampire_edible")
   );
}
