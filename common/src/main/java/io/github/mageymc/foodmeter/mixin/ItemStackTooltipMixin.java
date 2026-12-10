package io.github.mageymc.foodmeter.mixin;

import io.github.mageymc.foodmeter.FoodTooltipHelper;
import java.util.function.Consumer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStack.class)
public abstract class ItemStackTooltipMixin {
    @Inject(method = "addDetailsToTooltip", at = @At("TAIL"))
    private void foodmeter$appendFoodDetails(
            Item.TooltipContext context,
            TooltipDisplay display,
            @Nullable Player player,
            TooltipFlag tooltipFlag,
            Consumer<Component> builder,
            CallbackInfo ci) {
        if (display.shows(DataComponents.FOOD)) {
            FoodTooltipHelper.appendTooltip((ItemStack) (Object) this, player, tooltipFlag, builder);
        }
    }
}
