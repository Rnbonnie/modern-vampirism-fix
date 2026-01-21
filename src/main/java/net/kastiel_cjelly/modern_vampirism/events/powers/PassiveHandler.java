package net.kastiel_cjelly.modern_vampirism.events.powers;

import java.util.function.Consumer;
import net.kastiel_cjelly.modern_vampirism.events.ForEachPlayer;
import net.kastiel_cjelly.modern_vampirism.powers.AbstractPower;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public class PassiveHandler extends ForEachPlayer {
   private final String nbtName;
   private final AbstractPower power;

   public PassiveHandler(AbstractPower power) {
      this.nbtName = power.getNbtName();
      this.power = power;
   }

   @Override
   protected void doAction(MinecraftServer server, class_3222 player) {
      int lvl = VampireDataHelper.getPowerLevel(player, this.nbtName);

      for (Consumer<class_3222> passive : this.power.getPassives(lvl)) {
         passive.accept(player);
      }
   }
}
