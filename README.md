# FoodMeter

A small client-side mod for Minecraft 26.3 and 26.4 (Fabric and NeoForge) that shows saturation and food values directly on the vanilla HUD and item tooltips.

What it adds:
- A gold saturation bar drawn along the bottom of the vanilla hunger shanks.
- A pulsing preview on the hunger bar when holding edible food in your main hand or offhand, showing how much hunger and saturation one bite will restore.
- Nutrition, saturation, and "Can be eaten when full" lines on food item tooltips (English and Simplified Chinese included).
- An optional compact numeric readout (`16/20 · 8.5`) above the hunger bar, automatically shifted up when underwater so it stays clear of the air bubbles.

Works in singleplayer, Realms, and vanilla multiplayer servers with no server-side installation and no extra library mods required.

## Configuration

Edit `config/foodmeter.json` (generated on first launch):

```json
{
  "showSaturationOverlay": true,
  "showHeldFoodPreview": true,
  "pulsePreview": true,
  "showNumericReadout": false,
  "showTooltipDetails": true
}
```

## License

MIT
