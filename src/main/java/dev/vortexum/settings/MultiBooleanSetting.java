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


import java.util.List;
import java.util.function.Supplier;
import lombok.Generated;

public class MultiBooleanSetting extends Setting {
   public List<BooleanSetting> settings;

   public MultiBooleanSetting(
      String str,
      BooleanSetting... val
   ) {
      super(
         str
      );
      this.settings = List.of(
         val
      );
   }

   public MultiBooleanSetting of(
      String str,
      BooleanSetting... val
   ) {
      return new MultiBooleanSetting(
         str,
         val
      );
   }

   public boolean is(
      String str
   ) {
      return this.requireSetting(
            str
         )
         .isState();
   }

   public void set(
      String str,
      boolean flag
   ) {
      this.requireSetting(
            str
         )
         .setState(
            flag
         );
   }

   public MultiBooleanSetting visible(
      Supplier<Boolean> val
   ) {
      this.visible = val;
      return this;
   }

   private BooleanSetting requireSetting(
      String str
   ) {
      for (BooleanSetting val : this.settings) {
         if (val.name()
            .equalsIgnoreCase(
               str
            )) {
            return val;
         }
      }

      throw new NullPointerException(
         "Unknown list setting entry: "
            + str
      );
   }

   @Generated
   public List<BooleanSetting> getSettings() {
      return this.settings;
   }

   @Generated
   public void setSettings(
      List<BooleanSetting> list
   ) {
      this.settings = list;
   }
}
