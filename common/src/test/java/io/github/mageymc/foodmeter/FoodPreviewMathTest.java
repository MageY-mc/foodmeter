package io.github.mageymc.foodmeter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FoodPreviewMathTest {
    @Test
    void clampsFoodToMaxTwenty() {
        assertEquals(20, FoodPreviewMath.previewFoodLevel(16, 8));
        assertEquals(14, FoodPreviewMath.previewFoodLevel(6, 8));
        assertEquals(0, FoodPreviewMath.previewFoodLevel(0, -5));
        assertEquals(20, FoodPreviewMath.previewFoodLevel(1, Integer.MAX_VALUE));
    }

    @Test
    void saturationNeverExceedsNewFoodLevel() {
        // Eating steak (+8 nutrition, +12.8 saturation) when at 6 food / 2.0 sat -> food=14, sat=14.0 (capped at 14!)
        assertEquals(14.0F, FoodPreviewMath.previewSaturation(14, 2.0F, 12.8F), 0.001F);
        // Normal uncapped gain: food=20, sat=5.0 + 4.8 = 9.8
        assertEquals(9.8F, FoodPreviewMath.previewSaturation(20, 5.0F, 4.8F), 0.001F);
        assertEquals(0.0F, FoodPreviewMath.previewSaturation(10, 1.0F, -2.0F));
    }

    @Test
    void pulseAlphaStaysWithinBounds() {
        for (long t = 0; t < 2000; t += 75) {
            float a = FoodPreviewMath.pulseAlpha(t, 0.25F, 0.85F);
            assertTrue(a >= 0.25F && a <= 0.85F, "alpha out of range: " + a);
        }
        assertEquals(0.25F, FoodPreviewMath.pulseAlpha(0, 0.25F, 0.85F), 0.001F);
        assertEquals(0.85F, FoodPreviewMath.pulseAlpha(600, 0.25F, 0.85F), 0.001F);
        assertEquals(0.25F, FoodPreviewMath.pulseAlpha(1200, 0.25F, 0.85F), 0.001F);
    }

    @Test
    void withAlphaPacksArgbCorrectly() {
        assertEquals(0x80FFFFFF, FoodPreviewMath.withAlpha(0xFFFFFF, 0.5F));
        assertEquals(0xFF00FF00, FoodPreviewMath.withAlpha(0x00FF00, 1.0F));
    }
}
