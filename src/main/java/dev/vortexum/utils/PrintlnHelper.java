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


import java.io.PrintStream;

public class PrintlnHelper extends PrintStream {
   public PrintlnHelper(
      PrintStream val
   ) {
      super(
         val,
         true
      );
   }

   @Override
   public void println(
      String str
   ) {
      if (str
         != null) {
         for (String str2 : BaritoneBlocker.PTN) {
            if (str.contains(
               str2
            )) {
               return;
            }
         }
      }

      super.println(
         str
      );
   }

   @Override
   public void print(
      String str
   ) {
      if (str
         != null) {
         for (String str2 : BaritoneBlocker.PTN) {
            if (str.contains(
               str2
            )) {
               return;
            }
         }
      }

      super.print(
         str
      );
   }
}
