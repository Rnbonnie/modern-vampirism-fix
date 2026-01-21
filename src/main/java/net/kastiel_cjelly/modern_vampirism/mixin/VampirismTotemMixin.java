package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kastiel_cjelly.modern_vampirism.clans.AbstractClan;
import net.kastiel_cjelly.modern_vampirism.clans.MVClans;
import net.kastiel_cjelly.modern_vampirism.items.VampirismTotem;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.networking.packet.SyncDataS2CPacket;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.util.Hand;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.entity.damage.DamageTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class VampirismTotemMixin extends Entity {
   @Shadow
   public native ItemStack getStackInHand(Hand var1);

   @Shadow
   public abstract void setHealth(float var1);

   @Shadow
   public abstract boolean clearStatusEffects();

   @Shadow
   public abstract boolean addStatusEffect(StatusEffectInstance var1);

   protected VampirismTotemMixin(EntityType<?> entityType_1, World world_1) {
      super(entityType_1, world_1);
   }

   @Inject(at = @At("HEAD"), method = "tryUseTotem", cancellable = true)
   public void useVampirismTotem(DamageSource damageSource_1, CallbackInfoReturnable<Boolean> callback) {
      if (this.holdsTotem(this)) {
         AbstractClan clan = MVClans.NOONE;
         if (damageSource_1.getType().equals(DamageTypes.OUT_OF_WORLD)) {
            callback.setReturnValue(false);
            return;
         }

         clan = this.deleteTotem(this, clan);
         this.setHealth(1.0F);
         this.clearStatusEffects();
         this.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 125, 2));
         this.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 350, 4));
         this.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 100, 2));
         this.getWorld().sendEntityStatus(this, (byte)39);
         PlayerEntity player = (PlayerEntity)(Object)this;
         if (((IEntityDataSaver)player).getPersistentData().getInt("clan") == 0) {
            NbtCompound exp = ((IEntityDataSaver)player).getPersistentData().getCompound("exp");
            exp.putInt("needed", 16);
            ((IEntityDataSaver)player).getPersistentData().put("exp", exp);
         }

         ((IEntityDataSaver)player).getPersistentData().putInt("clan", clan.getNumber());
         player.sendMessage(Text.translatable(clan.clanName));
         if ((Object)this instanceof ServerPlayerEntity sp) {
            SyncDataS2CPacket.syncData(sp);
            ServerPlayNetworking.send(sp, MVMessages.SHOW_TOTEM_ID, PacketByteBufs.create().writeItemStack(clan.totem.getDefaultStack()));
         }

         callback.setReturnValue(true);
      }
   }

   private boolean holdsTotem(VampirismTotemMixin entity) {
      return this.holdsTotemIn(entity, Hand.OFF_HAND) || this.holdsTotemIn(entity, Hand.MAIN_HAND);
   }

   private boolean holdsTotemIn(VampirismTotemMixin entity, Hand hand_2) {
      return entity.getStackInHand(hand_2).getItem().getClass() == VampirismTotem.class;
   }

   private AbstractClan deleteTotem(VampirismTotemMixin entity, AbstractClan clan) {
      if (this.holdsTotemIn(entity, Hand.OFF_HAND)) {
         clan = ((VampirismTotem)entity.getStackInHand(Hand.OFF_HAND).getItem()).clan;
         entity.getStackInHand(Hand.OFF_HAND).decrement(1);
         return clan;
      } else if (this.holdsTotemIn(entity, Hand.MAIN_HAND)) {
         clan = ((VampirismTotem)entity.getStackInHand(Hand.MAIN_HAND).getItem()).clan;
         entity.getStackInHand(Hand.MAIN_HAND).decrement(1);
         return clan;
      } else {
         return MVClans.NOONE;
      }
   }
}
