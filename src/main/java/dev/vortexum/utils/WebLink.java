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


import java.io.Serializable;

public class WebLink implements Serializable {
   private final String url;
   private final String label;

   public static WebLink create(
      String str,
      String str2
   ) {
      str = str.substring(
         0,
         Math.min(
            str.length(),
            31
         )
      );
      return new WebLink(
         str,
         str2
      );
   }

   protected WebLink(
      String str,
      String str2
   ) {
      this.label = str;
      this.url = str2;
   }

   public String getUrl() {
      return this.url;
   }

   public String getLabel() {
      return this.label;
   }
}
