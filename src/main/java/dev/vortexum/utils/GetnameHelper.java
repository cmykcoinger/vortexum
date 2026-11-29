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

public class GetnameHelper {
   private String name;
   private String command;
   private KeybindSetting bind;

   @Generated
   public GetnameHelper(
      String str,
      String str2,
      KeybindSetting val
   ) {
      this.name = str;
      this.command = str2;
      this.bind = val;
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public String getCommand() {
      return this.command;
   }

   @Generated
   public KeybindSetting getBind() {
      return this.bind;
   }
}
