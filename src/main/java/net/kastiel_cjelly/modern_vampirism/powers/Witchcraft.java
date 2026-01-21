package net.kastiel_cjelly.modern_vampirism.powers;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import net.kastiel_cjelly.modern_vampirism.networking.packet.GlobalSyncer;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityGoalAccessor;
import net.kastiel_cjelly.modern_vampirism.utils.ISummoned;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.VexEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.EntityPose;

public class Witchcraft extends AbstractPower {
   protected Witchcraft() {
      super(Set.of(2, 3));
   }

   @Override
   public String getNbtName() {
      return "witchcraft";
   }

   @Override
   protected List<Consumer<ServerPlayerEntity>> getPassives() {
      return List.of(AbstractPower.EMPTY_POWER, AbstractPower.EMPTY_POWER, AbstractPower.EMPTY_POWER, AbstractPower.EMPTY_POWER);
   }

   @Override
   protected List<Consumer<PlayerEntity>> getClientPassives() {
      return List.of(AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT, AbstractPower.EMPTY_POWER_CLIENT);
   }

   @Override
   public Optional<Consumer<ServerPlayerEntity>> getActive(int index) {
      switch (index) {
         case 3:
            return Optional.of(player -> {
               NbtCompound plData = ((IEntityDataSaver)player).getPersistentData();
               turnBat(player, !plData.getBoolean("isBat"));
            });
         case 4:
            return Optional.of(
               player -> {
                  for (int i = 0; i < 4; i++) {
                     VexEntity vex = (VexEntity)EntityType.VEX
                        .spawn(player.getServerWorld(), player.getBlockPos().up(3), SpawnReason.MOB_SUMMONED);
                     ((ISummoned)vex).setSummoner(player);
                     ((IEntityGoalAccessor)vex).getTargetSelector().add(0, new ActiveTargetGoal(vex, HostileEntity.class, true));
                     player.getServerWorld()
                        .spawnParticles(
                           ParticleTypes.SMOKE.getType(), vex.getX(), vex.getY(), vex.getZ(), 128, 0.2, 0.2, 0.2, 0.01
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

   public static void turnBat(ServerPlayerEntity player, boolean toBat) {
      NbtCompound plData = ((IEntityDataSaver)player).getPersistentData();
      if (toBat) {
         player.getAbilities().allowFlying = true;
         player.getAbilities().flying = true;
         player.sendAbilitiesUpdate();
      } else {
         player.getAbilities().allowFlying = !player.interactionManager.isSurvivalLike();
         player.getAbilities().flying = !player.interactionManager.isSurvivalLike();
         player.sendAbilitiesUpdate();
      }

      player.getServerWorld()
         .spawnParticles(
            ParticleTypes.SMOKE.getType(), player.getX(), player.getY() + 1.0, player.getZ(), 128, 0.5, 1.0, 0.5, 0.01
         );
      plData.putBoolean("isBat", toBat);
      player.setPose(EntityPose.CROUCHING);
      GlobalSyncer.receive(player);
   }
}
