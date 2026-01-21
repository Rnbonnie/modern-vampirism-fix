package net.kastiel_cjelly.modern_vampirism.gui;

import java.util.ArrayList;
import java.util.List;
import net.kastiel_cjelly.modern_vampirism.clans.AbstractClan;
import net.kastiel_cjelly.modern_vampirism.networking.packet.SyncDataPostPacket;
import net.kastiel_cjelly.modern_vampirism.powers.AbstractPower;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextWidget;
import net.minecraft.client.gui.widget.MultilineTextWidget;

public class VampireUpgradeScreen extends Screen {
   private TextWidget clanLabel;
   private TextWidget pointsLabel;
   private TextWidget powerLabel;
   public AbstractPower currentPower;
   private final List<MultilineTextWidget> descriptions = new ArrayList<>();
   private final List<ButtonWidget> activeSetButtons = new ArrayList<>();

   public VampireUpgradeScreen() {
      super(Text.literal("Upgrade Abilities"));
   }

   protected void init() {
      if (MinecraftClient.getInstance() != null) {
         if (MinecraftClient.getInstance().player != null) {
            NbtCompound plData = ((IEntityDataSaver)MinecraftClient.getInstance().player).getPersistentData();
            AbstractClan clan = AbstractClan.fromInt(plData.getInt("clan"));
            this.clanLabel = new TextWidget(
                  16,
                  1,
                  120,
                  60,
                  Text.translatable("gui.modern_vampirism.clan_label").append(": ").append(Text.translatable(clan.clanName)),
                  this.textRenderer
               )
               .alignLeft();
            this.powerLabel = new TextWidget(this.width / 2 + this.width / 4 - 60, 1, 60, 30, Text.empty(), this.textRenderer)
               .alignCenter();
            this.pointsLabel = new TextWidget(
                  16,
                  16,
                  120,
                  60,
                  Text.translatable("gui.modern_vampirism.points_label").append(": " + plData.getCompound("exp").getInt("points")),
                  this.textRenderer
               )
               .alignLeft();
            List<AbstractPower> powers = clan.powers.stream().toList();

            for (int i = 0; i < clan.powers.size(); i++) {
               this.createPowerButton(i, powers.get(i));
            }

            for (int i = 0; i < 4; i++) {
               this.descriptions.add(new MultilineTextWidget(this.width / 2 - 30, 24 + 64 * i, Text.empty(), this.textRenderer).setCentered(true));
               VampireUpgradeScreen.ActiveSetter setter = new VampireUpgradeScreen.ActiveSetter(i, this);
               this.activeSetButtons
                  .add(
                     ButtonWidget.builder(Text.literal("✔"), button -> setter.setActive())
                        .dimensions(this.width - 24, 32 + 64 * i, 16, 16)
                        .build()
                  );
            }

            for (MultilineTextWidget w : this.descriptions) {
               this.addDrawableChild(w);
               w.setCentered(false);
            }

            for (ButtonWidget bw : this.activeSetButtons) {
               this.addDrawableChild(bw);
               bw.active = false;
               bw.visible = false;
            }

            this.addDrawableChild(this.clanLabel);
            this.addDrawableChild(this.pointsLabel);
            this.addDrawableChild(this.powerLabel);
            if (this.currentPower != null) {
               this.showPowerInfo(this.currentPower);
            }
         }
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float delta) {
      this.renderBackground(context);
      super.render(context, mouseX, mouseY, delta);
   }

   public void resize(MinecraftClient client, int width, int height) {
      super.resize(client, width, height);

      for (ButtonWidget bw : this.activeSetButtons) {
         bw.setX(width - 24);
      }
   }

   private void createPowerButton(int i, AbstractPower power) {
      int level = power.getLevel(this.client.player);
      this.addDrawableChild(
         new TextWidget(
               16,
               48 + 16 * i,
               120,
               60,
               Text.translatable(power.getTranslatableName())
                  .append(Text.literal("    [" + "◆".repeat(level) + " ".repeat(4 - level) + "]")),
               this.textRenderer
            )
            .alignLeft()
      );
      ButtonWidget bw = ButtonWidget.builder(Text.literal("+"), button -> this.upgradePower(power))
         .dimensions(128, 68 + 16 * i, 16, 16)
         .build();
      NbtCompound plData = ((IEntityDataSaver)this.client.player).getPersistentData();
      bw.active = plData.getCompound("exp").getInt("points") >= 1 && power.getLevel(this.client.player) < 4;
      this.addDrawableChild(bw);
      this.addDrawableChild(
         ButtonWidget.builder(Text.literal("i"), button -> this.showPowerInfo(power)).dimensions(148, 68 + 16 * i, 16, 16).build()
      );
   }

   private void showPowerInfo(AbstractPower power) {
      if (this.client != null) {
         this.currentPower = power;
         this.powerLabel.setMessage(Text.translatable(power.getTranslatableName()));

         for (ButtonWidget bw : this.activeSetButtons) {
            bw.active = false;
            bw.visible = false;
         }

         for (int i = 0; i < 4; i++) {
            this.descriptions
               .get(i)
               .setMessage(Text.literal("◆".repeat(i + 1) + "\n").append(Text.translatable(power.getDescription(i))));
            if (power.isActive(i)) {
               this.activeSetButtons.get(i).visible = true;
               this.activeSetButtons.get(i).active = power.getLevel(this.client.player) >= i + 1;
            }
         }
      }
   }

   private void upgradePower(AbstractPower power) {
      if (this.client != null) {
         PlayerEntity player = this.client.player;
         if (player != null) {
            IEntityDataSaver plDataSaver = (IEntityDataSaver)player;
            VampireDataHelper.putCompoundInt(
               plDataSaver.getPersistentData(), List.of("exp", "points"), plDataSaver.getPersistentData().getCompound("exp").getInt("points") - 1
            );
            VampireDataHelper.putCompoundInt(plDataSaver.getPersistentData(), List.of("powers", power.getNbtName()), power.getLevel(player) + 1);
            SyncDataPostPacket.syncData(player);
            this.clearAndInit();
         }
      }
   }

   private static class ActiveSetter {
      final int i;
      final VampireUpgradeScreen screen;

      public ActiveSetter(int i, VampireUpgradeScreen screen) {
         this.i = i;
         this.screen = screen;
      }

      public void setActive() {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client != null) {
            PlayerEntity player = client.player;
            if (player != null) {
               NbtCompound plData = ((IEntityDataSaver)player).getPersistentData();
               VampireDataHelper.putCompoundString(plData, List.of("powers", "active", "power"), this.screen.currentPower.getNbtName());
               VampireDataHelper.putCompoundInt(plData, List.of("powers", "active", "level"), this.i + 1);
               VampireDataHelper.putCompoundInt(plData, List.of("powers", "active", "cooldown"), 0);
               SyncDataPostPacket.syncData(player);
            }
         }
      }
   }
}
