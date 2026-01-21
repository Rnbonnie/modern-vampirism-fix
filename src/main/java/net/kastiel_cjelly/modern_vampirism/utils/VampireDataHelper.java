package net.kastiel_cjelly.modern_vampirism.utils;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Stack;
import java.util.function.BiConsumer;
import net.kastiel_cjelly.modern_vampirism.networking.packet.SyncDataS2CPacket;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;

public class VampireDataHelper {
   public static final String SWIFTNESS = "swiftness";

   public static int getPowerLevel(PlayerEntity player, String power) {
      NbtCompound plData = ((IEntityDataSaver)player).getPersistentData();
      return plData.getCompound("powers").getInt(power);
   }

   public static boolean isVampire(ServerPlayerEntity player) {
      return ((IEntityDataSaver)player).getPersistentData().getInt("clan") != 0;
   }

   public static void addExp(ServerPlayerEntity player) {
      NbtCompound plData = ((IEntityDataSaver)player).getPersistentData();
      NbtCompound exp = plData.getCompound("exp");
      if (exp.getInt("current") + 1 >= exp.getInt("needed")) {
         exp.putInt("current", 0);
         exp.putInt("points", exp.getInt("points") + 1);
         exp.putInt("needed", exp.getInt("needed") * 2);
      } else {
         exp.putInt("current", exp.getInt("current") + 1);
      }

      plData.put("exp", exp);
      SyncDataS2CPacket.syncData(player);
   }

   public static void putCompoundInt(NbtCompound data, List<String> path, int value) {
      putCompoundSomething(data, path, (nbt, v) -> nbt.putInt(path.get(path.size() - 1), v), value);
   }

   public static void putCompoundString(NbtCompound data, List<String> path, String value) {
      putCompoundSomething(data, path, (nbt, v) -> nbt.putString(path.get(path.size() - 1), v), value);
   }

   public static <T> void putCompoundSomething(NbtCompound data, List<String> path, BiConsumer<NbtCompound, T> putter, T value) {
      Stack<NbtCompound> stack = new Stack<>();
      stack.push(data);

      for (String x : path.subList(0, path.size() - 1)) {
         stack.push(stack.peek().getCompound(x));
      }

      putter.accept(stack.peek(), value);

      for (String x : Lists.reverse(path.subList(0, path.size() - 1))) {
         NbtCompound c = stack.pop();
         stack.peek().put(x, c);
      }
   }
}
