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


public class XHelper {
   public final int x;
   public final int y;
   public final int w;
   public final int h;
   public final Runnable onClick;

   public XHelper(int x, int y, int w, int h, Runnable onClick) {
      this.x = x;
      this.y = y;
      this.w = w;
      this.h = h;
      this.onClick = onClick;
   }

   public int x() {
      return this.x;
   }

   public int y() {
      return this.y;
   }

   public int w() {
      return this.w;
   }

   public int h() {
      return this.h;
   }

   public Runnable onClick() {
      return this.onClick;
   }

   public boolean contains(
      double d,
      double d2
   ) {
      return d
            >= (double)this.x
         && d
            < (double)(this.x + this.w)
         && d2
            >= (double)this.y
         && d2
            < (double)(this.y + this.h);
   }

}
