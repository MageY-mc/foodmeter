package io.github.mageymc.foodmeter;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;

/** Draws the current saturation and the gains from one held food on the vanilla hunger bar. */
public final class FoodHudOverlay {
    public static final int SHANK_COUNT = 10;
    public static final int SHANK_STEP_PX = 8;
    public static final int SHANK_SIZE_PX = 9;

    private static final int BAND_WIDTH = 6;
    public static final int COLOR_SATURATION_GOLD = 0xFFD9A326;
    public static final int COLOR_PREVIEW_FOOD_RGB = 0x62E86B;
    public static final int COLOR_PREVIEW_SAT_RGB = 0xFFE066;

    private FoodHudOverlay() {}

    public static void render(
            GuiGraphicsExtractor graphics,
            Font font,
            Player player,
            int yLineBase,
            int xRight,
            int tickCount) {
        FoodMeterConfig cfg = FoodMeter.config();
        FoodData foodData = player.getFoodData();
        int food = foodData.getFoodLevel();
        float saturation = foodData.getSaturationLevel();

        int saturationY = yLineBase + SHANK_SIZE_PX - 3;

        if (cfg.showSaturationOverlay) {
            drawBand(graphics, xRight, saturationY, 0, saturation, COLOR_SATURATION_GOLD);
        }

        if (cfg.showHeldFoodPreview) {
            FoodProperties held = FoodPreviewMath.findHeldFood(player);
            if (held != null && player.canEat(held.canAlwaysEat())) {
                int afterFood = FoodPreviewMath.previewFoodLevel(food, held.nutrition());
                float afterSaturation = FoodPreviewMath.previewSaturation(afterFood, saturation, held.saturation());
                float alpha = cfg.pulsePreview
                        ? FoodPreviewMath.pulseAlpha(tickCount * 50L, 0.25F, 0.85F) : 0.75F;
                drawBand(graphics, xRight, yLineBase + 2, food, afterFood,
                        FoodPreviewMath.withAlpha(COLOR_PREVIEW_FOOD_RGB, alpha));
                drawBand(graphics, xRight, saturationY, saturation, afterSaturation,
                        FoodPreviewMath.withAlpha(COLOR_PREVIEW_SAT_RGB, alpha));
            }
        }

        if (cfg.showNumericReadout) {
            float roundedSaturation = Math.round(saturation * 10.0F) / 10.0F;
            String text = food + "/" + FoodPreviewMath.MAX_FOOD_LEVEL + " · " + roundedSaturation;
            boolean airBarVisible = player.isUnderWater() || player.getAirSupply() < player.getMaxAirSupply();
            int y = yLineBase - font.lineHeight - 1 - (airBarVisible ? 10 : 0);
            graphics.text(font, text, xRight - font.width(text), y, COLOR_SATURATION_GOLD, true);
        }
    }

    private static void drawBand(GuiGraphicsExtractor graphics, int xRight, int y, float from, float to, int color) {
        for (int i = 0; i < SHANK_COUNT && 2 * i < to; i++) {
            int start = filledPixels(from, i);
            int end = filledPixels(to, i);
            if (end > start) {
                int right = xRight - i * SHANK_STEP_PX - 1;
                graphics.fill(right - end, y, right - start, y + 2, color);
            }
        }
    }

    private static int filledPixels(float level, int shank) {
        float points = Math.clamp(level - 2 * shank, 0.0F, 2.0F);
        return (int) Math.ceil(points * (BAND_WIDTH / 2.0F));
    }
}
