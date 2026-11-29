package dev.vortexum.hud;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


public enum HudRectStyle {
   SHADER,
   THREADS;

   public static HudRectStyle fromLegacyUnusual(
      boolean flag
   ) {
      return flag
         ? THREADS
         : SHADER;
   }
}
