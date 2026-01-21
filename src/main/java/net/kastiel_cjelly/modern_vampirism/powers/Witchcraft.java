package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import net.kastiel_cjelly.modern_vampirism.networking.packet.GlobalSyncer;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityGoalAccessor;
import net.kastiel_cjelly.modern_vampirism.utils.ISummoned;
import net.minecraft.class_1299;
import net.minecraft.class_1400;
import net.minecraft.class_1588;
import net.minecraft.class_1634;
import net.minecraft.class_1657;
import net.minecraft.class_2398;
import net.minecraft.class_2487;
import net.minecraft.class_3222;
import net.minecraft.class_3730;
import net.minecraft.class_4050;

public class Witchcraft extends AbstractPower {
   protected Witchcraft() {
      super(Set.of(2, 3));
   }

   @Override
   public String getNbtName() {
      return "witchcraft";
   }

   @Override
   protected List<Consumer<class_3222>> getPassives() {
      return List.of(AbstractPower.EMPTY_POWER, AbstractPower.EMPTY_POWER, AbstractPower.EMPTY_POWER, AbstractPower.EMPTY_POWER);
   }

   @Override
   protected List<Consumer<class_1657>> getClientPassives() {
      return List.of(AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT);
   }

   @Override
   public Optional<Consumer<class_3222>> getActive(int index) {
      switch (index) {
         case 3:
            return Optional.of(player -> {
               class_2487 plData = ((IEntityDataSaver)player).getPersistentData();
               turnBat(player, !plData.method_10577("isBat"));
            });
         case 4:
            return Optional.of(
               player -> {
                  for (int i = 0; i < 4; i++) {
                     class_1634 vex = (class_1634)class_1299.field_6059
                        .method_47821(player.method_51469(), player.method_24515().method_10086(3), class_3730.field_16471);
                     ((ISummoned)vex).setSummoner(player);
                     ((IEntityGoalAccessor)vex).getTargetSelector().method_6277(0, new class_1400(vex, class_1588.class, true));
                     player.method_51469()
                        .method_14199(
                           class_2398.field_11251.method_29140(), vex.method_23317(), vex.method_23318(), vex.method_23321(), 128, 0.2, 0.2, 0.2, 0.01
                        );
                  }
               }
            );
         default:
            return super.getActive(index);
      }
   }

   @Override
   public Optional<Integer> getActiveCooldown(int index) {
      switch (index) {
         case 3:
            return Optional.of(0);
         case 4:
            return Optional.of(500);
         default:
            return super.getActiveCooldown(index);
      }
   }

   public static void turnBat(class_3222 player, boolean toBat) {
      class_2487 plData = ((IEntityDataSaver)player).getPersistentData();
      if (toBat) {
         player.method_31549().field_7478 = true;
         player.method_31549().field_7479 = true;
         player.method_7355();
      } else {
         player.method_31549().field_7478 = !player.field_13974.method_14267();
         player.method_31549().field_7479 = !player.field_13974.method_14267();
         player.method_7355();
      }

      player.method_51469()
         .method_14199(
            class_2398.field_11251.method_29140(), player.method_23317(), player.method_23318() + 1.0, player.method_23321(), 128, 0.5, 1.0, 0.5, 0.01
         );
      plData.method_10556("isBat", toBat);
      player.method_18380(class_4050.field_18081);
      GlobalSyncer.receive(player);
   }
}
