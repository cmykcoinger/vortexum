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


import lombok.Generated;
import net.minecraft.util.math.MathHelper;

public final class UpdatefpsHelper implements IMinecraft {
   private static int currentFPS;

   public static void updateFPS() {
      int n = mc.getCurrentFps();
      currentFPS = MathHelper.lerp(
         0.5F,
         n,
         currentFPS
      );
   }

   @Generated
   private UpdatefpsHelper() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   @Generated
   public static int getCurrentFPS() {
      return currentFPS;
   }
}
