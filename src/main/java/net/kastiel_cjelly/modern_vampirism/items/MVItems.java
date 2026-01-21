package net.kastiel_cjelly.modern_vampirism.items;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.kastiel_cjelly.modern_vampirism.clans.MVClans;
import net.minecraft.item.Item;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;

public class MVItems {
   public static final Item STRIDERS_TOTEM = registerItem("vampirism_totem_striders", new VampirismTotem(MVClans.STRIDERS));
   public static final Item EMPERORS_TOTEM = registerItem("vampirism_totem_emperors", new VampirismTotem(MVClans.EMPERORS));
   public static final Item KNIGHTS_TOTEM = registerItem("vampirism_totem_knights", new VampirismTotem(MVClans.KNIGHTS));
   public static final Item GUARDIANS_TOTEM = registerItem("vampirism_totem_guardians", new VampirismTotem(MVClans.GUARDIANS));
   public static final Item KEEPERS_TOTEM = registerItem("vampirism_totem_keepers", new VampirismTotem(MVClans.KEEPERS));
   public static final Item WHISPERS_TOTEM = registerItem("vampirism_totem_whispers", new VampirismTotem(MVClans.WHISPERS));

   private static Item registerItem(String name, Item item) {
      return (Item)Registry.register(Registries.ITEM, new Identifier("modern_vampirism", name), item);
   }

   private static void addItemsToGroup(FabricItemGroupEntries entries) {
      entries.add(STRIDERS_TOTEM);
      entries.add(EMPERORS_TOTEM);
      entries.add(KNIGHTS_TOTEM);
      entries.add(GUARDIANS_TOTEM);
      entries.add(KEEPERS_TOTEM);
      entries.add(WHISPERS_TOTEM);
   }

   public static void register() {
      ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(MVItems::addItemsToGroup);
   }
}
