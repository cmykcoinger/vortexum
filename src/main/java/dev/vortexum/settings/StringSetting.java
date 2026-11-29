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

public class StringSetting extends Setting {
   private String text;
   private final int maxLength;

   public StringSetting(
      String str,
      String str2
   ) {
      this(
         str,
         str2,
         32
      );
   }

   public StringSetting(
      String str,
      String str2,
      int n
   ) {
      super(
         str
      );
      this.maxLength = Math.max(
         1,
         n
      );
      this.setText(
         str2
      );
   }

   public void setText(
      String str
   ) {
      if (str
         == null) {
         this.text = "";
      } else {
         StringBuilder val = new StringBuilder();

         for (int i = 0;
            i
                  < str.length()
               && val.length()
                  < this.maxLength;
            i++
         ) {
            char val2 = str.charAt(
               i
            );
            if (!Character.isISOControl(
               val2
            )) {
               val.append(
                  val2
               );
            }
         }

         this.text = val.toString();
      }
   }

   public String get() {
      return this.text;
   }

   public StringSetting visible(
      Supplier<Boolean> val
   ) {
      this.visible = val;
      return this;
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public int getMaxLength() {
      return this.maxLength;
   }
}
