package io.github.mageymc.foodmeter.fabric;

import io.github.mageymc.foodmeter.FoodMeter;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public final class FoodMeterFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FoodMeter.init(FabricLoader.getInstance().getConfigDir());
    }
}
