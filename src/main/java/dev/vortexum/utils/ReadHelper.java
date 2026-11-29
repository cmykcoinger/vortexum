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


import java.io.InputStream;

public final class ReadHelper extends CloseHelper {
   public long a = 0L;

   public ReadHelper(InputStream var1) {
      super(var1);
   }

   @Override
   public final int read() throws java.io.IOException {
      int var1;
      if ((var1 = this.in.read()) != -1 && this.a >= 0L) {
         this.a++;
      }

      return var1;
   }

   @Override
   public final int read(byte[] var1, int var2, int var3) throws java.io.IOException {
      int var4;
      if ((var4 = this.in.read(var1, var2, var3)) > 0 && this.a >= 0L) {
         this.a += (long)var4;
      }

      return var4;
   }
}
