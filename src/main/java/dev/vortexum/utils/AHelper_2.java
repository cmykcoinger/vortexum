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



public final class AHelper_2 extends AHelper_6 {
   public final byte[] a = AHelper_5.a(65531);
   public int c = this.a.length;

   @Override
   public final void a() {
      if ((super.a & -16777216) == 0) {
         try {
            super.b = super.b << 8
               | this.a[this.c++] & 255;
            super.a = super.a << 8;
         } catch (ArrayIndexOutOfBoundsException var1) {
            throw new ClientUtil_Nwswno45();
         }
      }
   }
}
