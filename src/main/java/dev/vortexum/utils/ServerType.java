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

public enum ServerType {
   RW("RW"),
   HW("HW"),
   FT("FT"),
   SP("SP");

   private final String server;

   @Generated
   private ServerType(String var3) {
      this.server = var3;
   }

   @Generated
   public String getServer() {
      return this.server;
   }
}
