package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import net.kastiel_cjelly.modern_vampirism.effects.MVEffects;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1308;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_3222;

public class Hipnosis extends AbstractPower {
   public Hipnosis() {
      super(Set.of(0, 1, 2));
   }

   @Override
   public String getNbtName() {
      return "hipnosis";
   }

   @Override
   protected List<Consumer<class_3222>> getPassives() {
      return List.of(
         AbstractPower.EMPTY_POWER,
         AbstractPower.EMPTY_POWER,
         AbstractPower.EMPTY_POWER,
         player -> player.method_6092(new class_1293(class_1294.field_18980, 500))
      );
   }

   @Override
   protected List<Consumer<class_1657>> getClientPassives() {
      return List.of(AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT);
   }

   @Override
   public Optional<Consumer<class_3222>> getActive(int index) {
      switch (index) {
         case 1:
            return Optional.of(player -> player.method_6092(new class_1293(MVEffects.GOOD_SMELLING, 400)));
         case 2:
            return Optional.of(player -> player.method_6092(new class_1293(class_1294.field_5905, 500, 0, false, false)));
         case 3:
            return Optional.of(
               player -> player.method_51469()
                  .method_8390(class_1308.class, class_238.method_30048(player.method_19538(), 20.0, 20.0, 20.0), mob -> true)
                  .forEach(mob -> mob.method_6092(new class_1293(MVEffects.TRANQUILITY, 500)))
            );
         default:
            return super.getActive(index);
      }
   }

   @Override
   public Optional<Integer> getActiveCooldown(int index) {
      switch (index) {
         case 1:
            return Optional.of(500);
         case 2:
            return Optional.of(900);
         case 3:
            return Optional.of(900);
         default:
            return super.getActiveCooldown(index);
      }
   }
}
