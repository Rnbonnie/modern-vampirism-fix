package net.kastiel_cjelly.modern_vampirism.keys;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;

public class VampireKeyHandler {
   public static final String VAMPIRE_KEY_CATEGORY = "key.category.modern_vampirism";
   public static final String DRINK_BLOOD_KEY = "key.modern_vampirism.drink_blood";
   public static final String OPEN_MENU_KEY = "key.modern_vampirism.open_menu";
   public static final String USE_POWER_KEY = "key.modern_vampirism.use_power";
   public static final String DEBUG_KEY = "key.modern_vampirism_debug";
   public static KeyBinding drinkBlood;
   public static KeyBinding openMenu;
   public static KeyBinding debug;
   public static KeyBinding usePower;

   public static void registerKeyInputs() {
      ClientTickEvents.END_CLIENT_TICK.register(new DrinkBloodKey());
      ClientTickEvents.END_CLIENT_TICK.register(new OpenMenuKey());
      ClientTickEvents.END_CLIENT_TICK.register(new UsePowerKey());
      ClientTickEvents.END_CLIENT_TICK.register(new DebugKey());
   }

   public static void register() {
      drinkBlood = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.modern_vampirism.drink_blood", 86, "key.category.modern_vampirism"));
      openMenu = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.modern_vampirism.open_menu", 90, "key.category.modern_vampirism"));
      usePower = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.modern_vampirism.use_power", 67, "key.category.modern_vampirism"));
      debug = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.modern_vampirism_debug", 72, "key.category.modern_vampirism"));
      registerKeyInputs();
   }
}
