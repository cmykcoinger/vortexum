package dev.vortexum.render;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;



public final class ThemeHelper {
   private ThemeHelper() {
   }

   public static int theme() {
      try {
         return ColorUtil.getThemeColor();
      } catch (Throwable var1) {
         return ColorUtil.rgba(
            190,
            143,
            255,
            255
         );
      }
   }

   public static int alpha(
      int n,
      float f
   ) {
      return ColorUtil.applyAlpha(
         n,
         Math.max(
            0.0F,
            Math.min(
               1.0F,
               f
            )
         )
      );
   }
}
