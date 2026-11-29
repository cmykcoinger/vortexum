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


public class SettimerHelper_1 implements IMinecraft {
   public static void setTimer(
      float f
   ) {
      if (mc != null && mc.player != null) {
         mc.player.speed = f;
      }
   }

   public static void reset() {
      setTimer(1.0F);
   }
}
