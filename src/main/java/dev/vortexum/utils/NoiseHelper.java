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


import net.minecraft.util.math.MathHelper;

public final class NoiseHelper {
   private NoiseHelper() {
   }

   public static float noise(
      float f
   ) {
      int n = MathHelper.floor(
         f
      );
      int n2 = n
         + 1;
      float f2 = f
         - (float)n;
      float f3 = f2
         * f2
         * (
            3.0F
               - 2.0F
                  * f2
         );
      return MathHelper.lerp(
         f3,
         grad(
            n
         ),
         grad(
            n2
         )
      );
   }

   private static float grad(
      int n
   ) {
      int n2 = n
            * 1103515245
         + 12345;
      return (float)(
               n2
                     >> 16
                  & 255
            )
            / 127.5F
         - 1.0F;
   }
}
