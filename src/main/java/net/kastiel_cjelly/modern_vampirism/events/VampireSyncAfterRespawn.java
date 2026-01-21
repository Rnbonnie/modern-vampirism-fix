package net.kastiel_cjelly.modern_vampirism.events;

import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents.AfterRespawn;
import net.kastiel_cjelly.modern_vampirism.networking.packet.SyncDataS2CPacket;
import net.kastiel_cjelly.modern_vampirism.powers.Witchcraft;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.server.network.ServerPlayerEntity;

public class VampireSyncAfterRespawn implements AfterRespawn {
   public void afterRespawn(ServerPlayerEntity oldPlayer, ServerPlayerEntity newPlayer, boolean alive) {
      Witchcraft.turnBat(newPlayer, ((IEntityDataSaver)oldPlayer).getPersistentData().getBoolean("isBat"));
      SyncDataS2CPacket.syncData(newPlayer);
   }
}
