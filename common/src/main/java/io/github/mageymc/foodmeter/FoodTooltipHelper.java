package io.github.mageymc.foodmeter;

import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.jspecify.annotations.Nullable;

/** Formats the food component of an item using the game's tooltip number format. */
public final class FoodTooltipHelper {
    private FoodTooltipHelper() {}

    public static void appendTooltip(
            ItemStack stack,
            @Nullable Player player,
            TooltipFlag tooltipFlag,
            Consumer<Component> builder) {
        if (!FoodMeter.config().showTooltipDetails) {
            return;
        }
        FoodProperties food = stack.get(DataComponents.FOOD);
        if (food == null) {
            return;
        }

        String shanks = ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(food.nutrition() / 2.0);
        builder.accept(Component.translatableWithFallback(
                        "tooltip.foodmeter.nutrition",
                        "Nutrition: +%s (shanks: %s)",
                        food.nutrition(),
                        shanks)
                .withStyle(ChatFormatting.GOLD));

        String saturation = ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(food.saturation());
        String signedSaturation = food.saturation() >= 0 ? "+" + saturation : saturation;
        builder.accept(Component.translatableWithFallback(
                        "tooltip.foodmeter.saturation",
                        "Saturation: %s",
                        signedSaturation)
                .withStyle(ChatFormatting.YELLOW));
        if (food.canAlwaysEat()) {
            builder.accept(Component.translatableWithFallback(
                            "tooltip.foodmeter.always_edible",
                            "Can be eaten when full")
                    .withStyle(ChatFormatting.GRAY));
        }
    }
}
