package net.kastiel_cjelly.modern_vampirism.events.gui;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.kastiel_cjelly.modern_vampirism.tags.MVEntityTags;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;

public class BloodHudHandler implements HudRenderCallback {
   public static final class_2960 EMPTY_BLOOD = new class_2960("modern_vampirism", "textures/gui/blood_empty.png");
   public static final class_2960 FULL_BLOOD = new class_2960("modern_vampirism", "textures/gui/blood_full.png");
   public static final class_2960 FANGS = new class_2960("modern_vampirism", "textures/gui/fangs.png");

   public void onHudRender(class_332 drawContext, float tickDelta) {
      class_310 client = class_310.method_1551();
      if (client != null) {
         class_1657 player = client.field_1724;
         if (player != null) {
            if (((IEntityDataSaver)player).getPersistentData().method_10550("clan") != 0) {
               int x = 0;
               int y = 0;
               int width = client.method_22683().method_4486();
               int height = client.method_22683().method_4502();
               x = width / 3;
               y = height;
               class_2487 exp = ((IEntityDataSaver)player).getPersistentData().method_10562("exp");

               for (int i = 0; i < 4; i++) {
                  class_2960 id = EMPTY_BLOOD;
                  if ((float)exp.method_10550("current") / exp.method_10550("needed") >= (i + 1.0F) / 4.0F) {
                     id = FULL_BLOOD;
                  }

                  drawContext.method_25290(id, x - 20 - (int)(16.0 / client.method_22683().method_4495()), y - 10 - 9 * i, 0.0F, 0.0F, 8, 8, 8, 8);
               }

               drawContext.method_51439(
                  client.field_1772,
                  class_2561.method_43470(exp.method_10550("points") + ""),
                  x - 28 - (int)(16.0 / client.method_22683().method_4495()),
                  y - 19,
                  16056320,
                  true
               );
               if (client.field_1692 != null
                  && (
                     client.field_1692.method_5864().method_20210(MVEntityTags.HAS_BLOOD)
                        || client.field_1692.method_5864().method_20210(MVEntityTags.EFFECTED_BLOOD)
                  )) {
                  drawContext.method_25290(FANGS, width / 2 - 4, height / 2 + 8, 0.0F, 0.0F, 8, 8, 8, 8);
               }
            }
         }
      }
   }
}
