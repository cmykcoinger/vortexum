package dev.vortexum.render;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class ClientAssets {
   private static final String DEFAULT = "vortexum";
   private static final String ASSETS = resolveAssetsNamespace();

   private ClientAssets() {
   }

   public static String assets() {
      return ASSETS;
   }

   private static String resolveAssetsNamespace() {
      try {
         String var2;
         try (InputStream val = ClientAssets.class
               .getResourceAsStream("/META-INF/vortexum-ns.txt")) {
            if (val
               == null) {
               return "vortexum";
            }

            String name = new String(
                  val.readAllBytes(),
                  StandardCharsets.UTF_8
               )
               .trim();
            var2 = isValidResourceNamespace(
                  name
               )
               ? name
               : "vortexum";
         }

         return var2;
      } catch (IOException var5) {
         return "vortexum";
      }
   }

   public static boolean isValidResourceNamespace(
      String str
   ) {
      if (str
            != null
         && !str.isEmpty()
         )
       {
         for (int i = 0;
            i
               < str.length();
            i++
         ) {
            char val = str.charAt(
               i
            );
            boolean flag = val
                     >= 97
                  && val
                     <= 122
               || val
                     >= 48
                  && val
                     <= 57
               || val
                  == 95
               || val
                  == 46
               || val
                  == 45;
            if (!flag
               )
             {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }
}
