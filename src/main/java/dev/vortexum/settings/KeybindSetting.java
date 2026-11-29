package dev.vortexum.settings;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


import java.util.function.Supplier;
import lombok.Generated;

public class KeybindSetting extends Setting {
   private int key;

   public KeybindSetting(
      String str,
      int n
   ) {
      super(
         str
      );
      this.key = n;
   }

   public KeybindSetting visible(
      Supplier<Boolean> val
   ) {
      this.visible = val;
      return this;
   }

   @Generated
   public int getKey() {
      return this.key;
   }

   @Generated
   public void setKey(
      int n
   ) {
      this.key = n;
   }
}
