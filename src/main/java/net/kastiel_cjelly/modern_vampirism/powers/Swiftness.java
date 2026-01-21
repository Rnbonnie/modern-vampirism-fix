package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1657;
import net.minecraft.class_3222;

public class Swiftness extends AbstractPower {
   public Swiftness() {
      super(Set.of());
   }

   @Override
   public String getNbtName() {
      return "swiftness";
   }

   @Override
   protected List<Consumer<class_3222>> getPassives() {
      return List.of(
         player -> player.method_6092(new class_1293(class_1294.field_5904, 500, 1, false, false, false)),
         player -> player.method_6092(new class_1293(class_1294.field_5917, 500, 0, false, false, false)),
         AbstractPower.EMPTY_POWER,
         player -> player.method_6092(new class_1293(class_1294.field_5904, 500, 3, false, false, false))
      );
   }

   @Override
   protected List<Consumer<class_1657>> getClientPassives() {
      return List.of(AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, player -> player.method_49477(2.5F), AbstractPower.EMPTY_POWER_CLIENT);
   }
}
