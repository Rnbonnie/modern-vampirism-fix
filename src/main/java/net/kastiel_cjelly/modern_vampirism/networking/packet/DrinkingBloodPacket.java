package net.kastiel_cjelly.modern_vampirism.networking.packet;

import java.util.Map;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.kastiel_cjelly.modern_vampirism.config.BloodTasteConfig;
import net.kastiel_cjelly.modern_vampirism.tags.MVEntityTags;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.VampireDataHelper;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.server.MinecraftServer;

public class DrinkingBloodPacket {
   private static final Map<EntityType, Consumer<PlayerEntity>> BLOOD_EFFECTS = Map.ofEntries(
      Map.entry(EntityType.ENDERMAN, player -> Items.CHORUS_FRUIT.finishUsing(ItemStack.EMPTY, player.getWorld(), player)),
      Map.entry(EntityType.SPIDER, player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 300))),
      Map.entry(EntityType.GLOW_SQUID, player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 300))),
      Map.entry(EntityType.HUSK, player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 300))),
      Map.entry(EntityType.DROWNED, player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 300))),
      Map.entry(EntityType.ZOMBIE, player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 300))),
      Map.entry(EntityType.WARDEN, player -> player.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 300)))
   );

   public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler, PacketByteBuf buf, PacketSender sender) {
      int entityId = buf.readVarInt();
      server.execute(() -> {
         if (((IEntityDataSaver)player).getPersistentData().getInt("clan") != 0) {
            Entity entity = player.getWorld().getEntityById(entityId);
            if (entity != null) {
               if (entity.getType().isIn(MVEntityTags.HAS_BLOOD) || entity.getType().isIn(MVEntityTags.EFFECTED_BLOOD)) {
                  player.getHungerManager().add(BloodTasteConfig.getFoodDelta(entity), BloodTasteConfig.getSaturation(entity));
                  VampireDataHelper.addExp(player);
                  entity.damage(
                     new DamageSource(player.getWorld().getRegistryManager().get(RegistryKeys.DAMAGE_TYPE).entryOf(DamageTypes.PLAYER_ATTACK), player), 1.0F
                  );
                  player.getServerWorld()
                     .spawnParticles(
                        new DustParticleEffect(DustParticleEffect.RED, 1.0F),
                        entity.getX(),
                        entity.getY() + entity.getHeight() / 2.0F,
                        entity.getZ(),
                        128,
                        0.2,
                        0.2,
                        0.2,
                        0.1
                     );
               }

               if (entity.getType().isIn(MVEntityTags.EFFECTED_BLOOD)) {
                  BLOOD_EFFECTS.get(entity.getType()).accept(player);
               }
            }
         }
      });
   }
}
