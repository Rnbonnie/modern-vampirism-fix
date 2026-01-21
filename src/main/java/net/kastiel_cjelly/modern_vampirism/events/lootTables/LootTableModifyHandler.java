package net.kastiel_cjelly.modern_vampirism.events.lootTables;

import java.util.List;
import net.fabricmc.fabric.api.loot.v2.LootTableSource;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents.Modify;
import net.kastiel_cjelly.modern_vampirism.items.MVItems;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.resource.ResourceManager;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootManager;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.LootTable;

public class LootTableModifyHandler implements Modify {
   private static final LootPool.Builder builder = LootPool.builder()
      .with(ItemEntry.builder(MVItems.EMPERORS_TOTEM).weight(1))
      .with(ItemEntry.builder(MVItems.GUARDIANS_TOTEM).weight(1))
      .with(ItemEntry.builder(MVItems.KEEPERS_TOTEM).weight(1))
      .with(ItemEntry.builder(MVItems.KNIGHTS_TOTEM).weight(1))
      .with(ItemEntry.builder(MVItems.STRIDERS_TOTEM).weight(1))
      .with(ItemEntry.builder(MVItems.WHISPERS_TOTEM).weight(1))
      .with(ItemEntry.builder(Items.AIR).weight(6));
   private static final List<Identifier> ids = List.of(
      LootTables.ANCIENT_CITY_CHEST, LootTables.BASTION_TREASURE_CHEST, LootTables.END_CITY_TREASURE_CHEST, LootTables.JUNGLE_TEMPLE_CHEST, LootTables.WOODLAND_MANSION_CHEST, LootTables.STRONGHOLD_CORRIDOR_CHEST, LootTables.NETHER_BRIDGE_CHEST
   );

   public void modifyLootTable(ResourceManager resourceManager, LootManager lootManager, Identifier id, LootTable.Builder tableBuilder, LootTableSource source) {
      if (ids.contains(id)) {
         tableBuilder.pool(builder);
      }
   }
}
