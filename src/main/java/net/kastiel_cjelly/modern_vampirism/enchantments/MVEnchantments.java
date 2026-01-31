package net.kastiel_cjelly.modern_vampirism.enchantments;

import net.kastiel_cjelly.modern_vampirism.ModernVampirism;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class MVEnchantments {
    public static final Enchantment SUNSCREEN = new SunscreenEnchantment();

    public static void register() {
        Registry.register(Registries.ENCHANTMENT, new Identifier(ModernVampirism.MOD_ID, "sunscreen"), SUNSCREEN);
    }
}
