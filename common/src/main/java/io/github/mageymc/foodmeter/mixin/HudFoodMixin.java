package io.github.mageymc.foodmeter.mixin;

import io.github.mageymc.foodmeter.FoodHudOverlay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public abstract class HudFoodMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    private int tickCount;

    @Inject(method = "extractFood", at = @At("TAIL"))
    private void foodmeter$afterExtractFood(
            GuiGraphicsExtractor graphics,
            Player player,
            int yLineBase,
            int xRight,
            CallbackInfo ci) {
        FoodHudOverlay.render(graphics, this.minecraft.font, player, yLineBase, xRight, this.tickCount);
    }
}
