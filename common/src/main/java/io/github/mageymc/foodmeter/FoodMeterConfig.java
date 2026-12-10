package io.github.mageymc.foodmeter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FoodMeterConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public boolean showSaturationOverlay = true;
    public boolean showHeldFoodPreview = true;
    public boolean pulsePreview = true;
    public boolean showNumericReadout = false;
    public boolean showTooltipDetails = true;

    public static FoodMeterConfig defaults() {
        return new FoodMeterConfig();
    }

    public static FoodMeterConfig load(Path file) {
        if (Files.isRegularFile(file)) {
            try {
                FoodMeterConfig loaded = GSON.fromJson(Files.readString(file), FoodMeterConfig.class);
                if (loaded != null) {
                    return loaded;
                }
            } catch (Exception e) {
                FoodMeter.LOGGER.warn("Failed to read {}, using defaults: {}", file, e.getMessage());
            }
        }
        FoodMeterConfig created = defaults();
        save(file, created);
        return created;
    }

    public static void save(Path file, FoodMeterConfig config) {
        try {
            if (file.getParent() != null) {
                Files.createDirectories(file.getParent());
            }
            Files.writeString(file, GSON.toJson(config) + System.lineSeparator());
        } catch (IOException e) {
            FoodMeter.LOGGER.warn("Failed to save {}: {}", file, e.getMessage());
        }
    }
}
