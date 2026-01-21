package net.kastiel_cjelly.modern_vampirism.events;

import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents.CopyFrom;
import net.kastiel_cjelly.modern_vampirism.networking.packet.SyncDataS2CPacket;
import net.kastiel_cjelly.modern_vampirism.powers.Witchcraft;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_3222;

public class VampireTransitingDataHandler implements CopyFrom {
   public void copyFromPlayer(class_3222 oldPlayer, class_3222 newPlayer, boolean alive) {
      Witchcraft.turnBat(newPlayer, ((IEntityDataSaver)oldPlayer).getPersistentData().method_10577("isBat"));
      ((IEntityDataSaver)newPlayer).setPersistentData(((IEntityDataSaver)oldPlayer).getPersistentData());
      SyncDataS2CPacket.syncData(newPlayer);
   }
}
