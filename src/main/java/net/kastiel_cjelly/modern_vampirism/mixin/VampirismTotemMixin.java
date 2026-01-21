package net.kastiel_cjelly.modern_vampirism.mixin;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kastiel_cjelly.modern_vampirism.clans.AbstractClan;
import net.kastiel_cjelly.modern_vampirism.clans.MVClans;
import net.kastiel_cjelly.modern_vampirism.items.VampirismTotem;
import net.kastiel_cjelly.modern_vampirism.networking.MVMessages;
import net.kastiel_cjelly.modern_vampirism.networking.packet.SyncDataS2CPacket;
import net.kastiel_cjelly.modern_vampirism.utils.IEntityDataSaver;
import net.minecraft.class_1268;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_8111;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1309.class)
public abstract class VampirismTotemMixin extends class_1297 {
   @Shadow
   public native class_1799 method_5998(class_1268 var1);

   @Shadow
   public abstract void method_6033(float var1);

   @Shadow
   public abstract boolean method_6012();

   @Shadow
   public abstract boolean method_6092(class_1293 var1);

   protected VampirismTotemMixin(class_1299<?> entityType_1, class_1937 world_1) {
      super(entityType_1, world_1);
   }

   @Inject(at = @At("HEAD"), method = "tryUseTotem", cancellable = true)
   public void useVampirismTotem(class_1282 damageSource_1, CallbackInfoReturnable<Boolean> callback) {
      if (this.holdsTotem(this)) {
         AbstractClan clan = MVClans.NOONE;
         if (damageSource_1.method_48792().equals(class_8111.field_42347)) {
            callback.setReturnValue(false);
            return;
         }

         clan = this.deleteTotem(this, clan);
         this.method_6033(1.0F);
         this.method_6012();
         this.method_6092(new class_1293(class_1294.field_5924, 125, 2));
         this.method_6092(new class_1293(class_1294.field_5898, 350, 4));
         this.method_6092(new class_1293(class_1294.field_5907, 100, 2));
         this.method_37908().method_8421(this, (byte)39);
         class_1657 player = (class_1657)this;
         if (((IEntityDataSaver)player).getPersistentData().method_10550("clan") == 0) {
            class_2487 exp = ((IEntityDataSaver)player).getPersistentData().method_10562("exp");
            exp.method_10569("needed", 16);
            ((IEntityDataSaver)player).getPersistentData().method_10566("exp", exp);
         }

         ((IEntityDataSaver)player).getPersistentData().method_10569("clan", clan.getNumber());
         player.method_43496(class_2561.method_43471(clan.clanName));
         if (this instanceof class_3222 sp) {
            SyncDataS2CPacket.syncData(sp);
            ServerPlayNetworking.send(sp, MVMessages.SHOW_TOTEM_ID, PacketByteBufs.create().method_10793(clan.totem.method_7854()));
         }

         callback.setReturnValue(true);
      }
   }

   private boolean holdsTotem(VampirismTotemMixin entity) {
      return this.holdsTotemIn(entity, class_1268.field_5810) || this.holdsTotemIn(entity, class_1268.field_5808);
   }

   private boolean holdsTotemIn(VampirismTotemMixin entity, class_1268 hand_2) {
      return entity.method_5998(hand_2).method_7909().getClass() == VampirismTotem.class;
   }

   private AbstractClan deleteTotem(VampirismTotemMixin entity, AbstractClan clan) {
      if (this.holdsTotemIn(entity, class_1268.field_5810)) {
         clan = ((VampirismTotem)entity.method_5998(class_1268.field_5810).method_7909()).clan;
         entity.method_5998(class_1268.field_5810).method_7934(1);
         return clan;
      } else if (this.holdsTotemIn(entity, class_1268.field_5808)) {
         clan = ((VampirismTotem)entity.method_5998(class_1268.field_5808).method_7909()).clan;
         entity.method_5998(class_1268.field_5808).method_7934(1);
         return clan;
      } else {
         return MVClans.NOONE;
      }
   }
}
