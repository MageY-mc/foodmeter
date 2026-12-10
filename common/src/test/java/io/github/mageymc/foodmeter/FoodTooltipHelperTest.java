package io.github.mageymc.foodmeter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class FoodTooltipHelperTest {
    @BeforeAll
    static void loadItems() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void steakShowsFourShanksAndItsActualSaturation() {
        assertEquals(List.of(
                Component.translatableWithFallback("tooltip.foodmeter.nutrition", "Nutrition: +%s (shanks: %s)", 8, "4").getContents(),
                Component.translatableWithFallback("tooltip.foodmeter.saturation", "Saturation: %s", "+12.8").getContents()
        ), details(foodStack(Items.COOKED_BEEF, Foods.COOKED_BEEF)));
    }

    @Test
    void usesStackSpecificFoodValuesAndAlwaysEdibleFlag() {
        ItemStack apple = foodStack(Items.APPLE, new FoodProperties(3, -0.25F, true));
        assertEquals(List.of(
                Component.translatableWithFallback("tooltip.foodmeter.nutrition", "Nutrition: +%s (shanks: %s)", 3, "1.5").getContents(),
                Component.translatableWithFallback("tooltip.foodmeter.saturation", "Saturation: %s", "-0.25").getContents(),
                Component.translatableWithFallback("tooltip.foodmeter.always_edible", "Can be eaten when full").getContents()
        ), details(apple));
    }

    @Test
    void skipsNonFoodAndDisabledDetails() {
        assertTrue(details(new ItemStack(Holder.direct(Items.STICK))).isEmpty());
        FoodMeterConfig config = FoodMeter.config();
        boolean previous = config.showTooltipDetails;
        try {
            config.showTooltipDetails = false;
            assertTrue(details(foodStack(Items.GOLDEN_APPLE, Foods.GOLDEN_APPLE)).isEmpty());
        } finally {
            config.showTooltipDetails = previous;
        }
    }

    private static ItemStack foodStack(Item item, FoodProperties food) {
        ItemStack stack = new ItemStack(Holder.direct(item));
        stack.set(DataComponents.FOOD, food);
        return stack;
    }

    private static List<ComponentContents> details(ItemStack stack) {
        List<ComponentContents> lines = new ArrayList<>();
        FoodTooltipHelper.appendTooltip(stack, null, TooltipFlag.NORMAL, line -> lines.add(line.getContents()));
        return lines;
    }
}
