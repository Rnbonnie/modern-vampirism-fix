package net.kastiel_cjelly.modern_vampirism.gui;

import java.util.ArrayList;
import java.util.List;
import net.kastiel_cjelly.modern_vampirism.clans.AbstractClan;
import net.kastiel_cjelly.modern_vampirism.networking.packet.SyncDataPostPacket;
import net.kastiel_cjelly.modern_vampirism.powers.AbstractPower;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_7842;
import net.minecraft.class_7940;

public class VampireUpgradeScreen extends class_437 {
   private class_7842 clanLabel;
   private class_7842 pointsLabel;
   private class_7842 powerLabel;
   public AbstractPower currentPower;
   private final List<class_7940> descriptions = new ArrayList<>();
   private final List<class_4185> activeSetButtons = new ArrayList<>();

   public VampireUpgradeScreen() {
      super(class_2561.method_43470("Upgrade Abilities"));
   }

   protected void method_25426() {
      if (class_310.method_1551() != null) {
         if (class_310.method_1551().field_1724 != null) {
            class_2487 plData = ((IEntityDataSaver)class_310.method_1551().field_1724).getPersistentData();
            AbstractClan clan = AbstractClan.fromInt(plData.method_10550("clan"));
            this.clanLabel = new class_7842(
                  16,
                  1,
                  120,
                  60,
                  class_2561.method_43471("gui.modern_vampirism.clan_label").method_27693(": ").method_10852(class_2561.method_43471(clan.clanName)),
                  this.field_22793
               )
               .method_48596();
            this.powerLabel = new class_7842(this.field_22789 / 2 + this.field_22789 / 4 - 60, 1, 60, 30, class_2561.method_43473(), this.field_22793)
               .method_48597();
            this.pointsLabel = new class_7842(
                  16,
                  16,
                  120,
                  60,
                  class_2561.method_43471("gui.modern_vampirism.points_label").method_27693(": " + plData.method_10562("exp").method_10550("points")),
                  this.field_22793
               )
               .method_48596();
            List<AbstractPower> powers = clan.powers.stream().toList();

            for (int i = 0; i < clan.powers.size(); i++) {
               this.createPowerButton(i, powers.get(i));
            }

            for (int i = 0; i < 4; i++) {
               this.descriptions.add(new class_7940(this.field_22789 / 2 - 30, 24 + 64 * i, class_2561.method_43473(), this.field_22793).method_48981(true));
               VampireUpgradeScreen.ActiveSetter setter = new VampireUpgradeScreen.ActiveSetter(i, this);
               this.activeSetButtons
                  .add(
                     class_4185.method_46430(class_2561.method_43470("✔"), button -> setter.setActive())
                        .method_46434(this.field_22789 - 24, 32 + 64 * i, 16, 16)
                        .method_46431()
                  );
            }

            for (class_7940 w : this.descriptions) {
               this.method_37063(w);
               w.method_48981(false);
            }

            for (class_4185 bw : this.activeSetButtons) {
               this.method_37063(bw);
               bw.field_22763 = false;
               bw.field_22764 = false;
            }

            this.method_37063(this.clanLabel);
            this.method_37063(this.pointsLabel);
            this.method_37063(this.powerLabel);
            if (this.currentPower != null) {
               this.showPowerInfo(this.currentPower);
            }
         }
      }
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      super.method_25394(context, mouseX, mouseY, delta);
   }

   public void method_25410(class_310 client, int width, int height) {
      super.method_25410(client, width, height);

      for (class_4185 bw : this.activeSetButtons) {
         bw.method_46421(width - 24);
      }
   }

   private void createPowerButton(int i, AbstractPower power) {
      int level = power.getLevel(this.field_22787.field_1724);
      this.method_37063(
         new class_7842(
               16,
               48 + 16 * i,
               120,
               60,
               class_2561.method_43471(power.getTranslatableName())
                  .method_10852(class_2561.method_43470("    [" + "◆".repeat(level) + " ".repeat(4 - level) + "]")),
               this.field_22793
            )
            .method_48596()
      );
      class_4185 bw = class_4185.method_46430(class_2561.method_43470("+"), button -> this.upgradePower(power))
         .method_46434(128, 68 + 16 * i, 16, 16)
         .method_46431();
      class_2487 plData = ((IEntityDataSaver)this.field_22787.field_1724).getPersistentData();
      bw.field_22763 = plData.method_10562("exp").method_10550("points") >= 1 && power.getLevel(this.field_22787.field_1724) < 4;
      this.method_37063(bw);
      this.method_37063(
         class_4185.method_46430(class_2561.method_43470("i"), button -> this.showPowerInfo(power)).method_46434(148, 68 + 16 * i, 16, 16).method_46431()
      );
   }

   private void showPowerInfo(AbstractPower power) {
      if (this.field_22787 != null) {
         this.currentPower = power;
         this.powerLabel.method_25355(class_2561.method_43471(power.getTranslatableName()));

         for (class_4185 bw : this.activeSetButtons) {
            bw.field_22763 = false;
            bw.field_22764 = false;
         }

         for (int i = 0; i < 4; i++) {
            this.descriptions
               .get(i)
               .method_25355(class_2561.method_43470("◆".repeat(i + 1) + "\n").method_10852(class_2561.method_43471(power.getDescription(i))));
            if (power.isActive(i)) {
               this.activeSetButtons.get(i).field_22764 = true;
               this.activeSetButtons.get(i).field_22763 = power.getLevel(this.field_22787.field_1724) >= i + 1;
            }
         }
      }
   }

   private void upgradePower(AbstractPower power) {
      if (this.field_22787 != null) {
         class_1657 player = this.field_22787.field_1724;
         if (player != null) {
            IEntityDataSaver plDataSaver = (IEntityDataSaver)player;
            VampireDataHelper.putCompoundInt(
               plDataSaver.getPersistentData(), List.of("exp", "points"), plDataSaver.getPersistentData().method_10562("exp").method_10550("points") - 1
            );
            VampireDataHelper.putCompoundInt(plDataSaver.getPersistentData(), List.of("powers", power.getNbtName()), power.getLevel(player) + 1);
            SyncDataPostPacket.syncData(player);
            this.method_41843();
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
         class_310 client = class_310.method_1551();
         if (client != null) {
            class_1657 player = client.field_1724;
            if (player != null) {
               class_2487 plData = ((IEntityDataSaver)player).getPersistentData();
               VampireDataHelper.putCompoundString(plData, List.of("powers", "active", "power"), this.screen.currentPower.getNbtName());
               VampireDataHelper.putCompoundInt(plData, List.of("powers", "active", "level"), this.i + 1);
               VampireDataHelper.putCompoundInt(plData, List.of("powers", "active", "cooldown"), 0);
               SyncDataPostPacket.syncData(player);
            }
         }
      }
   }
}
