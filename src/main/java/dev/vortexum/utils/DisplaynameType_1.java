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


public enum DisplaynameType_1 {
   RUSSIAN("Русский"),
   ENGLISH("English"),
   UKRAINIAN("Українська");

   private final String displayName;

   private DisplaynameType_1(String var3) {
      this.displayName = var3;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public DisplaynameType_1 next() {
      DisplaynameType_1[] val = values();
      return val[(
            this.ordinal() + 1
         )
         % val.length];
   }
}
