package net.kastiel_cjelly.modern_vampirism.utils;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Stack;
import java.util.function.BiConsumer;
import net.kastiel_cjelly.modern_vampirism.networking.packet.SyncDataS2CPacket;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import net.minecraft.class_3222;

public class VampireDataHelper {
   public static final String SWIFTNESS = "swiftness";

   public static int getPowerLevel(class_1657 player, String power) {
      class_2487 plData = ((IEntityDataSaver)player).getPersistentData();
      return plData.method_10562("powers").method_10550(power);
   }

   public static boolean isVampire(class_3222 player) {
      return ((IEntityDataSaver)player).getPersistentData().method_10550("clan") != 0;
   }

   public static void addExp(class_3222 player) {
      class_2487 plData = ((IEntityDataSaver)player).getPersistentData();
      class_2487 exp = plData.method_10562("exp");
      if (exp.method_10550("current") + 1 >= exp.method_10550("needed")) {
         exp.method_10569("current", 0);
         exp.method_10569("points", exp.method_10550("points") + 1);
         exp.method_10569("needed", exp.method_10550("needed") * 2);
      } else {
         exp.method_10569("current", exp.method_10550("current") + 1);
      }

      plData.method_10566("exp", exp);
      SyncDataS2CPacket.syncData(player);
   }

   public static void putCompoundInt(class_2487 data, List<String> path, int value) {
      putCompoundSomething(data, path, (nbt, v) -> nbt.method_10569(path.get(path.size() - 1), v), value);
   }

   public static void putCompoundString(class_2487 data, List<String> path, String value) {
      putCompoundSomething(data, path, (nbt, v) -> nbt.method_10582(path.get(path.size() - 1), v), value);
   }

   public static <T> void putCompoundSomething(class_2487 data, List<String> path, BiConsumer<class_2487, T> putter, T value) {
      Stack<class_2487> stack = new Stack<>();
      stack.push(data);

      for (String x : path.subList(0, path.size() - 1)) {
         stack.push(stack.peek().method_10562(x));
      }

      putter.accept(stack.peek(), value);

      for (String x : Lists.reverse(path.subList(0, path.size() - 1))) {
         class_2487 c = stack.pop();
         stack.peek().method_10566(x, c);
      }
   }
}
