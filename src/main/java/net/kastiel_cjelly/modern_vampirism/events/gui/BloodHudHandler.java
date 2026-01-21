package net.kastiel_cjelly.modern_vampirism.events.gui;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.kastiel_cjelly.modern_vampirism.tags.MVEntityTags;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class BloodHudHandler implements HudRenderCallback {
   public static final Identifier EMPTY_BLOOD = new Identifier("modern_vampirism", "textures/gui/blood_empty.png");
   public static final Identifier FULL_BLOOD = new Identifier("modern_vampirism", "textures/gui/blood_full.png");
   public static final Identifier FANGS = new Identifier("modern_vampirism", "textures/gui/fangs.png");

   public void onHudRender(DrawContext drawContext, float tickDelta) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null) {
         PlayerEntity player = client.player;
         if (player != null) {
            if (((IEntityDataSaver)player).getPersistentData().getInt("clan") != 0) {
               int x = 0;
               int y = 0;
               int width = client.getWindow().getScaledWidth();
               int height = client.getWindow().getScaledHeight();
               x = width / 3;
               y = height;
               NbtCompound exp = ((IEntityDataSaver)player).getPersistentData().getCompound("exp");

               for (int i = 0; i < 4; i++) {
                  Identifier id = EMPTY_BLOOD;
                  if ((float)exp.getInt("current") / exp.getInt("needed") >= (i + 1.0F) / 4.0F) {
                     id = FULL_BLOOD;
                  }

                  drawContext.drawTexture(id, x - 20 - (int)(16.0 / client.getWindow().getScaleFactor()), y - 10 - 9 * i, 0.0F, 0.0F, 8, 8, 8, 8);
               }

               drawContext.drawText(
                  client.textRenderer,
                  Text.literal(exp.getInt("points") + ""),
                  x - 28 - (int)(16.0 / client.getWindow().getScaleFactor()),
                  y - 19,
                  16056320,
                  true
               );
               if (client.targetedEntity != null
                  && (
                     client.targetedEntity.getType().isIn(MVEntityTags.HAS_BLOOD)
                        || client.targetedEntity.getType().isIn(MVEntityTags.EFFECTED_BLOOD)
                  )) {
                  drawContext.drawTexture(FANGS, width / 2 - 4, height / 2 + 8, 0.0F, 0.0F, 8, 8, 8, 8);
               }
            }
         }
      }
   }
}
