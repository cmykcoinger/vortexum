package dev.vortexum.utils;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;


public class SwingProgressUtil {
   private static boolean currentDirection = true;
   private static float lastSwingProgress = 0.0F;
   private static boolean wasSwinging = false;

   public static void updateSwing(
      float f
   ) {
      boolean flag = f
         > 0.01F;
      if (flag
         && !wasSwinging) {
         currentDirection = !currentDirection;
      }

      wasSwinging = flag;
      lastSwingProgress = f;
   }

   public static boolean getCurrentDirection() {
      return currentDirection;
   }

   public static void reset() {
      currentDirection = true;
      lastSwingProgress = 0.0F;
      wasSwinging = false;
   }
}
