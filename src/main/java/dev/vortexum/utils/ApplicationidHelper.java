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


public final class ApplicationidHelper {
   public static final long APPLICATION_ID = 1222303455381684355L;
   public static final String NAME = "Vortexum";
   public static final String LARGE_IMAGE_KEY = "logo";
   public static final String TELEGRAM_BUTTON_LABEL = "Телеграмм";
   public static final String TELEGRAM_BUTTON_URL = "https://t.me/vortexumbeta";

   private ApplicationidHelper() {
   }

   public static String applicationId() {
      return String.valueOf(1222303455381684355L);
   }
}
