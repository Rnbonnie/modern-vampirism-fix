package net.kastiel_cjelly.modern_vampirism.networking.packet;

import java.util.List;
import java.util.Optional;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.powers.AbstractPower;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_3222;
import net.minecraft.class_3244;
import net.minecraft.server.MinecraftServer;

public class UsePowerPacket {
   public static void receive(MinecraftServer server, class_3222 player, class_3244 handler, class_2540 buf, PacketSender sender) {
      class_2487 plData = ((IEntityDataSaver)player).getPersistentData();
      class_2487 power = plData.method_10562("powers").method_10562("active");
      Optional<AbstractPower> pwo = VampirePowers.get(power.method_10558("power"));
      pwo.ifPresent(pw -> {
         if (pw.getLevel(player) >= power.method_10550("level")) {
            pw.getActive(power.method_10550("level")).ifPresent(pwr -> {
               if (power.method_10550("cooldown") == 0) {
                  pwr.accept(player);
                  VampireDataHelper.putCompoundInt(plData, List.of("powers", "active", "cooldown"), pw.getActiveCooldown(power.method_10550("level")).get());
               }
            });
         }
      });
   }
}
