package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1657;
import net.minecraft.class_3222;

public class Mightiness extends AbstractPower {
   public Mightiness() {
      super(Set.of());
   }

   @Override
   public String getNbtName() {
      return "mightiness";
   }

   @Override
   protected List<Consumer<class_3222>> getPassives() {
      return List.of(
         player -> player.method_6092(new class_1293(class_1294.field_5910, 500, 0)),
         player -> player.method_6092(new class_1293(class_1294.field_5907, 500, 1)),
         AbstractPower.EMPTY_POWER,
         player -> player.method_6092(new class_1293(class_1294.field_5910, 500, 2))
      );
   }

   @Override
   protected List<Consumer<class_1657>> getClientPassives() {
      return List.of(AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT);
   }
}
