package net.kastiel_cjelly.modern_vampirism.networking.packet;

import java.util.List;
import java.util.Optional;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.powers.AbstractPower;
import net.kastiel_cjelly.modern_vampirism.powers.VampirePowers;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.MinecraftServer;

public class UsePowerPacket {
    public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler, PacketByteBuf buf, PacketSender sender) {
        
        // Здесь нет данных для чтения из buf, поэтому сразу переходим на серверный поток
        
        server.execute(() -> {
            // Проверяем что игрок ещё онлайн
            if (player.isDisconnected()) {
                return;
            }
            
            NbtCompound plData = ((IEntityDataSaver)player).getPersistentData();
            NbtCompound power = plData.getCompound("powers").getCompound("active");
            Optional<AbstractPower> pwo = VampirePowers.get(power.getString("power"));
            
            pwo.ifPresent(pw -> {
                if (pw.getLevel(player) >= power.getInt("level")) {
                    pw.getActive(power.getInt("level")).ifPresent(pwr -> {
                        if (power.getInt("cooldown") == 0) {
                            pwr.accept(player);
                            VampireDataHelper.putCompoundInt(plData, List.of("powers", "active", "cooldown"), pw.getActiveCooldown(power.getInt("level")).get());
                        }
                    });
                }
            });
        });
    }
}
