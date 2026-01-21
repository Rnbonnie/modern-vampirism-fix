package net.kastiel_cjelly.modern_vampirism.networking.packet;

import java.util.Map;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.config.BloodTasteConfig;
import net.kastiel_cjelly.modern_vampirism.tags.MVEntityTags;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2390;
import net.minecraft.class_2540;
import net.minecraft.class_3222;
import net.minecraft.class_3244;
import net.minecraft.class_7924;
import net.minecraft.class_8111;
import net.minecraft.server.MinecraftServer;

public class DrinkingBloodPacket {
   private static final Map<class_1299, Consumer<class_1657>> BLOOD_EFFECTS = Map.ofEntries(
      Map.entry(class_1299.field_6091, player -> class_1802.field_8233.method_7861(class_1799.field_8037, player.method_37908(), player)),
      Map.entry(class_1299.field_6079, player -> player.method_6092(new class_1293(class_1294.field_5899, 300))),
      Map.entry(class_1299.field_28402, player -> player.method_6092(new class_1293(class_1294.field_5912, 300))),
      Map.entry(class_1299.field_6071, player -> player.method_6092(new class_1293(class_1294.field_5903, 300))),
      Map.entry(class_1299.field_6123, player -> player.method_6092(new class_1293(class_1294.field_5903, 300))),
      Map.entry(class_1299.field_6051, player -> player.method_6092(new class_1293(class_1294.field_5903, 300))),
      Map.entry(class_1299.field_38095, player -> player.method_6092(new class_1293(class_1294.field_38092, 300)))
   );

   public static void receive(MinecraftServer server, class_3222 player, class_3244 handler, class_2540 buf, PacketSender sender) {
      int entityId = buf.method_10816();
      server.execute(() -> {
         if (((IEntityDataSaver)player).getPersistentData().method_10550("clan") != 0) {
            class_1297 entity = player.method_37908().method_8469(entityId);
            if (entity != null) {
               if (entity.method_5864().method_20210(MVEntityTags.HAS_BLOOD) || entity.method_5864().method_20210(MVEntityTags.EFFECTED_BLOOD)) {
                  player.method_7344().method_7585(BloodTasteConfig.getFoodDelta(entity), BloodTasteConfig.getSaturation(entity));
                  VampireDataHelper.addExp(player);
                  entity.method_5643(
                     new class_1282(player.method_37908().method_30349().method_30530(class_7924.field_42534).method_40290(class_8111.field_42320), player), 1.0F
                  );
                  player.method_51469()
                     .method_14199(
                        new class_2390(class_2390.field_28272, 1.0F),
                        entity.method_23317(),
                        entity.method_23318() + entity.method_17682() / 2.0F,
                        entity.method_23321(),
                        128,
                        0.2,
                        0.2,
                        0.2,
                        0.1
                     );
               }

               if (entity.method_5864().method_20210(MVEntityTags.EFFECTED_BLOOD)) {
                  BLOOD_EFFECTS.get(entity.method_5864()).accept(player);
               }
            }
         }
      });
   }
}
