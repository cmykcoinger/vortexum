package dev.vortexum.rotation;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


public class MouseGCD implements IMinecraft {
   public static float getFixedRotation(
      float f
   ) {
      return getDeltaMouse(
            f
         )
         * getGCDValue();
   }

   public static float getGCDValue() {
      return (float)((double)getGCD() * 0.15);
   }

   public static float getGCD() {
      double y = mc
               != null
            && mc.options != null
         ? (Double)mc.options.getMouseSensitivity().getValue()
         : 0.5;
      double y2 = y
            * 0.6F
         + 0.2F;
      return (float)(
         y2
            * y2
            * y2
            * 8.0
      );
   }

   public static float getDeltaMouse(
      float f
   ) {
      return (float)Math.round(
         f
            / getGCDValue()
      );
   }

   public static float getFixedDelta(
      float f,
      float f2
   ) {
      float x = getGCDValue();
      float x2 = f
         - f2;
      return f2
         + (float)Math.round(
               x2
                  / x
            )
            * x;
   }
}
