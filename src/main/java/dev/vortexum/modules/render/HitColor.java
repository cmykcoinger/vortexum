package dev.vortexum.modules.render;

import dev.vortexum.core.Category;
import dev.vortexum.core.Module;
import dev.vortexum.render.VisualColor;
import dev.vortexum.settings.IntegerSetting;
import dev.vortexum.settings.ModeSetting;
import dev.vortexum.settings.NumberSetting;
import dev.vortexum.settings.Setting;

/** Replaces the red damage flash on hurt entities with your own colour. */
public class HitColor extends Module {
   public static HitColor INSTANCE = new HitColor();
   /** Vanilla OverlayTexture hurt colour (ARGB, alpha = how much of the model stays visible). */
   public static final int VANILLA = 0xB2FF0000;
   private final ModeSetting colorMode = new ModeSetting("Цвет", VisualColor.THEME, VisualColor.MODES);
   private final IntegerSetting customColor = new IntegerSetting("Свой цвет", 0xFF8A2BE2).visible(() -> this.colorMode.is(VisualColor.CUSTOM));
   private final NumberSetting strength = new NumberSetting("Сила окраски", 35.0F, 5.0F, 95.0F, 5.0F);

   public HitColor() {
      super("HitColor", "Свой цвет вспышки при ударе", Category.RENDER);
      this.addSettings(new Setting[]{this.colorMode, this.customColor, this.strength});
   }

   /** ARGB to write into the hurt rows of the overlay texture. */
   public int getOverlayColor() {
      if (!this.isEnable()) {
         return VANILLA;
      }

      int color = VisualColor.pick(this.colorMode.getCurrent(), this.customColor.getValue(), 0);
      int alpha = Math.round(255.0F * (1.0F - this.strength.get() / 100.0F));
      return alpha << 24 | color & 0xFFFFFF;
   }

   public boolean isAnimated() {
      return this.isEnable() && !this.colorMode.is(VisualColor.CUSTOM);
   }
}
