package io.github.mageymc.foodmeter;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import org.jspecify.annotations.Nullable;

/** Hunger and saturation gains from eating one item. */
public final class FoodPreviewMath {
    public static final int MAX_FOOD_LEVEL = 20;
    private static final long PULSE_PERIOD_MS = 1_200L;

    private FoodPreviewMath() {}

    /**
     * Computes the resulting food level after eating food with {@code nutrition}, clamped to [0, 20].
     */
    public static int previewFoodLevel(int currentFood, int nutrition) {
        return Math.clamp((long) currentFood + nutrition, 0, MAX_FOOD_LEVEL);
    }

    /**
     * Computes the resulting saturation level after eating, clamped to [0.0f, previewFoodLevel].
     * Remember vanilla FoodData rule: saturation can never exceed the new foodLevel!
     */
    public static float previewSaturation(int previewFoodLevel, float currentSaturation, float addedSaturation) {
        return Math.clamp(currentSaturation + addedSaturation, 0.0F, (float) previewFoodLevel);
    }

    /**
     * Computes a smooth breathing opacity in [minAlpha, maxAlpha] for pulsing held-food previews.
     */
    public static float pulseAlpha(long nowMs, float minAlpha, float maxAlpha) {
        double phase = Math.floorMod(nowMs, PULSE_PERIOD_MS) * (2.0 * Math.PI / PULSE_PERIOD_MS);
        double fraction = (1.0 - Math.cos(phase)) * 0.5;
        return (float) (minAlpha + ((double) maxAlpha - minAlpha) * fraction);
    }

    /**
     * Finds the first currently edible food in the player's main hand or offhand; null if neither can be eaten.
     */
    public static @Nullable FoodProperties findHeldFood(Player player) {
        return selectEdibleFood(
                player.getMainHandItem().get(DataComponents.FOOD),
                player.getOffhandItem().get(DataComponents.FOOD),
                player.canEat(false),
                player.canEat(true));
    }

    static @Nullable FoodProperties selectEdibleFood(
            @Nullable FoodProperties mainHand,
            @Nullable FoodProperties offHand,
            boolean canEatNormal,
            boolean canEatAlways) {
        if (isEdible(mainHand, canEatNormal, canEatAlways)) {
            return mainHand;
        }
        if (isEdible(offHand, canEatNormal, canEatAlways)) {
            return offHand;
        }
        return null;
    }

    private static boolean isEdible(@Nullable FoodProperties food, boolean canEatNormal, boolean canEatAlways) {
        return food != null && (food.canAlwaysEat() ? canEatAlways : canEatNormal);
    }

    /**
     * Combines an RGB hex color (e.g. 0xF5B942) with an opacity in [0.0f, 1.0f] into 0xAARRGGBB.
     */
    public static int withAlpha(int rgb, float alpha) {
        int a = Math.clamp(Math.round(alpha * 255.0F), 0, 255);
        return (a << 24) | (rgb & 0x00FFFFFF);
    }
}
