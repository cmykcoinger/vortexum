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

public class BooleanSetting extends Setting {
   private boolean state;
   private int key = -1;

   public BooleanSetting(
      String str,
      boolean flag
   ) {
      super(
         str
      );
      this.state = flag;
   }

   public static BooleanSetting of(
      String str,
      boolean flag
   ) {
      return new BooleanSetting(
         str,
         flag
      );
   }

   public BooleanSetting visible(
      Supplier<Boolean> val
   ) {
      this.visible = val;
      return this;
   }

   @Generated
   public boolean isState() {
      return this.state;
   }

   @Generated
   public int getKey() {
      return this.key;
   }

   @Generated
   public void setState(
      boolean flag
   ) {
      this.state = flag;
   }

   @Generated
   public void setKey(
      int n
   ) {
      this.key = n;
   }
}
