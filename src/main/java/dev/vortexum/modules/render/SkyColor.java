package dev.vortexum.modules.render;

import dev.vortexum.core.Category;
import dev.vortexum.core.Module;
import dev.vortexum.render.VisualColor;
import dev.vortexum.settings.BooleanSetting;
import dev.vortexum.settings.IntegerSetting;
import dev.vortexum.settings.ModeSetting;
import dev.vortexum.settings.NumberSetting;
import dev.vortexum.settings.Setting;

/** Recolours the sky, horizon fog and clouds (time and fog distance stay in CustomWorld). */
public class SkyColor extends Module {
   public static SkyColor INSTANCE = new SkyColor();
   private final ModeSetting colorMode = new ModeSetting("Цвет неба", VisualColor.THEME, VisualColor.MODES);
   private final IntegerSetting customColor = new IntegerSetting("Свой цвет неба", 0xFFFF7AC8).visible(() -> this.colorMode.is(VisualColor.CUSTOM));
   private final BooleanSetting fog = new BooleanSetting("Горизонт в цвет неба", true);
   private final BooleanSetting clouds = new BooleanSetting("Облака в цвет неба", true);
   private final BooleanSetting dayCycle = new BooleanSetting("Учитывать время суток", true);
   private final NumberSetting brightness = new NumberSetting("Яркость", 100.0F, 10.0F, 150.0F, 5.0F);

   public SkyColor() {
      super("SkyColor", "Свой цвет неба, горизонта и облаков", Category.RENDER);
      this.addSettings(new Setting[]{this.colorMode, this.customColor, this.fog, this.clouds, this.dayCycle, this.brightness});
   }

   /** Maps a vanilla colour to the chosen one, keeping the vanilla day/night brightness when asked. */
   public int recolor(int vanilla, int offset) {
      int color = VisualColor.pick(this.colorMode.getCurrent(), this.customColor.getValue(), offset);
      float factor = this.brightness.get() / 100.0F;
      if (this.dayCycle.isState()) {
         factor *= Math.min(1.0F, VisualColor.brightness(vanilla) * 1.1F);
      }

      return vanilla & 0xFF000000 | VisualColor.scale(color, factor) & 0xFFFFFF;
   }

   public boolean isFog() {
      return this.isEnable() && this.fog.isState();
   }

   public boolean isClouds() {
      return this.isEnable() && this.clouds.isState();
   }
}
