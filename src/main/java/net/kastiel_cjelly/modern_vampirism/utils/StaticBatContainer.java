package net.kastiel_cjelly.modern_vampirism.utils;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.passive.BatEntity;

@Environment(EnvType.CLIENT)
public class StaticBatContainer {
   public static BatEntity bat;
}
