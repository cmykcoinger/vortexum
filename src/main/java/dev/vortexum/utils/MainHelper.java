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



public class MainHelper {
   public static void main(
      String[] val
   ) {
      if (val.length
         == 0) {
         System.out.println("Usage: java StringEncryptor <string to encrypt>");
         System.out.println("Example: java StringEncryptor \"My Secret API Key\"");
      } else {
         String text = String.join(
            " ",
            val
         );
         String text2 = EncryptHelper.encrypt(
            text
         );
         System.out.println("═══════════════════════════════════════");
         System.out.println("String Encryption Tool");
         System.out.println("═══════════════════════════════════════");
         System.out
            .println(
               "Plaintext:  "
                  + text
            );
         System.out
            .println(
               "Encrypted:  "
                  + text2
            );
         System.out.println("");
         System.out.println("Usage in code:");
         System.out
            .println(
               "String value = NativeCrypto.loadString(\""
                  + text2
                  + "\");"
            );
         System.out.println("═══════════════════════════════════════");
         String text3 = EncryptHelper.decrypt(
            text2
         );
         if (text3.equals(
            text
         )) {
            System.out.println("✓ Verification successful");
         } else {
            System.out.println("✗ Verification failed!");
         }
      }
   }
}
