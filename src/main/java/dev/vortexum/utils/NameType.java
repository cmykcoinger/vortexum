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


public enum NameType {
   CUSTOM("CUSTOM"),
   D_HELPER("D.HELPER"),
   FROSTINE("FROSTINE"),
   SPRING("SPRING"),
   AUTUMN("AUTUMN"),
   GLADIATOR("GLADIATOR"),
   PALADIN("PALADIN"),
   LUXE("LUXE"),
   STAFF("STAFF"),
   SUPPORT("SUPPORT"),
   ETERNITY("ETERNITY"),
   OVERLORD("OVERLORD"),
   D_ADMIN("D.ADMIN"),
   POVELITEL("POVELITEL"),
   IMPERATOR("IMPERATOR"),
   LEGENDA("LEGENDA"),
   PRAVITEL("PRAVITEL"),
   PHOENIX("PHOENIX"),
   PLAYER("PLAYER");

   private final String name;

   private NameType(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }

   public static NameType fromString(
      String str
   ) {
      for (NameType val : values()) {
         if (val.name
            .equalsIgnoreCase(
               str
            )) {
            return val;
         }
      }

      return null;
   }
}
