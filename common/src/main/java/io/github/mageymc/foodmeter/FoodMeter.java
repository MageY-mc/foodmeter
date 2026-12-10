package io.github.mageymc.foodmeter;

import java.nio.file.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FoodMeter {
    public static final String MOD_ID = "foodmeter";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static FoodMeterConfig config = FoodMeterConfig.defaults();

    private FoodMeter() {}

    public static void init(Path configDir) {
        config = FoodMeterConfig.load(configDir.resolve(MOD_ID + ".json"));
        LOGGER.info("FoodMeter initialized (config: {})", configDir.resolve(MOD_ID + ".json"));
    }

    public static FoodMeterConfig config() {
        return config;
    }
}
