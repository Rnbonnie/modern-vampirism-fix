package net.kastiel_cjelly.modern_vampirism.tags;

import net.minecraft.entity.EntityType;
import net.minecraft.util.Identifier;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.registry.RegistryKeys;

public class MVEntityTags {
   public static final TagKey<EntityType<?>> HAS_BLOOD = TagKey.of(RegistryKeys.ENTITY_TYPE, new Identifier("modern_vampirism", "has_blood"));
   public static final TagKey<EntityType<?>> UNDEAD = TagKey.of(RegistryKeys.ENTITY_TYPE, new Identifier("modern_vampirism", "undead"));
   public static final TagKey<EntityType<?>> EFFECTED_BLOOD = TagKey.of(
      RegistryKeys.ENTITY_TYPE, new Identifier("modern_vampirism", "effected_blood")
   );
}
