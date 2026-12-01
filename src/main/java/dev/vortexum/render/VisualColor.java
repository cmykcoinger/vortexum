package dev.vortexum.render;

import java.awt.Color;

/** Shared colour helpers for the cosmetic visual modules (theme / custom / rainbow). */
public final class VisualColor {
   public static final String THEME = "Тема";
   public static final String CUSTOM = "Свой";
   public static final String RAINBOW = "Радуга";
   public static final String[] MODES = new String[]{THEME, CUSTOM, RAINBOW};

   private VisualColor() {
   }

   /** Resolves an opaque ARGB colour for the given mode. {@code offset} shifts theme gradients and rainbow hue. */
   public static int pick(String mode, int custom, int offset) {
      int color;
      if (CUSTOM.equals(mode)) {
         color = custom;
      } else if (RAINBOW.equals(mode)) {
         float hue = (float)((System.currentTimeMillis() + (long)offset * 25L) % 4000L) / 4000.0F;
         color = Color.HSBtoRGB(hue, 0.7F, 1.0F);
      } else {
         try {
            color = ColorUtil.getThemeColor(offset);
         } catch (Throwable ignored) {
            color = 0xFF8A7CFF;
         }
      }

      return 0xFF000000 | color & 0xFFFFFF;
   }

   public static int withAlpha(int color, float alpha) {
      int a = Math.max(0, Math.min(255, (int)(alpha * 255.0F)));
      return a << 24 | color & 0xFFFFFF;
   }

   public static int scale(int color, float factor) {
      int r = Math.min(255, (int)((float)(color >> 16 & 0xFF) * factor));
      int g = Math.min(255, (int)((float)(color >> 8 & 0xFF) * factor));
      int b = Math.min(255, (int)((float)(color & 0xFF) * factor));
      return color & 0xFF000000 | r << 16 | g << 8 | b;
   }

   public static float brightness(int color) {
      return (float)Math.max(color >> 16 & 0xFF, Math.max(color >> 8 & 0xFF, color & 0xFF)) / 255.0F;
   }
}
