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

public class IntegerSetting extends Setting {
   private int value;

   public IntegerSetting(
      String str,
      int n
   ) {
      super(
         str
      );
      this.value = n;
   }

   public IntegerSetting visible(
      Supplier<Boolean> val
   ) {
      this.visible = val;
      return this;
   }

   @Generated
   public int getValue() {
      return this.value;
   }

   @Generated
   public void setValue(
      int n
   ) {
      this.value = n;
   }
}
