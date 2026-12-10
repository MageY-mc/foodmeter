package io.github.mageymc.foodmeter.neoforge;

import io.github.mageymc.foodmeter.FoodMeter;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;

@Mod(value = FoodMeter.MOD_ID, dist = Dist.CLIENT)
public final class FoodMeterNeoForge {
    public FoodMeterNeoForge() {
        FoodMeter.init(FMLPaths.CONFIGDIR.get());
    }
}
