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


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import lombok.Generated;

public final class ResetHelper_14 {
   public static void reset(
      String str
   ) throws IOException {
      Path val = Paths.get(
         str
      );
      if (Files.exists(
         val
      )) {
         new File(
               str
            )
            .delete();
      }

      Files.createFile(
         val
      );
   }

   public static boolean exists(
      String str
   ) {
      return Files.exists(
         Paths.get(
            str
         )
      );
   }

   @Generated
   private ResetHelper_14() {
      throw new UnsupportedOperationException(
         "This is a utility class and cannot be instantiated"
      );
   }
}
