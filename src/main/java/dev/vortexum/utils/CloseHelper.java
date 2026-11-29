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


import java.io.FilterInputStream;
import java.io.InputStream;

public class CloseHelper extends FilterInputStream {
   public CloseHelper(InputStream var1) {
      super(var1);
   }

   @Override
   public void close() {
   }
}
