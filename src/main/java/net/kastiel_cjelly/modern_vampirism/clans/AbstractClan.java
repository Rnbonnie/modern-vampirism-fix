package net.kastiel_cjelly.modern_vampirism.clans;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.kastiel_cjelly.modern_vampirism.powers.AbstractPower;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;

public abstract class AbstractClan {
   private static List<AbstractClan> CLANS = new ArrayList<>();
   public final Set<AbstractPower> powers;
   public final String clanName;
   public Item totem;
   private Identifier totem_id;

   public static AbstractClan fromInt(int clan) {
      return CLANS.get(clan);
   }

   protected static String genClanName(String name) {
      return "clan.modern_vampirism." + name;
   }

   public static void addClan(AbstractClan clan) {
      CLANS.add(clan);
   }

   protected AbstractClan(Identifier totem, Set<AbstractPower> powers, String clanName) {
      this.powers = powers;
      this.clanName = clanName;
      this.totem_id = totem;
   }

   public int getNumber() {
      return CLANS.indexOf(this);
   }

   public boolean isEmpty() {
      return false;
   }

   public static void injectTotems() {
      for (AbstractClan x : CLANS) {
         x.totem = (Item)Registries.ITEM.get(x.totem_id);
      }
   }
}
