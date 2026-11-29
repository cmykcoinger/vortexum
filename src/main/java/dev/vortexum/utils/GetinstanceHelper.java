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


public class GetinstanceHelper {
   private static final IClientAction_EDlHLyjx INSTANCE = (IClientAction_EDlHLyjx)(System.getProperty("os.name").toLowerCase().startsWith("windows") ? new GetmediasessionsHelper_1() : new GetmediasessionsHelper());

   public static IClientAction_EDlHLyjx getInstance() {
      return INSTANCE;
   }
}
