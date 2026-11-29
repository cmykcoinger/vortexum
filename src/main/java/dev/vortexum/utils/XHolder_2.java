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



public class XHolder_2 {
   public final float x;
   public final float y;
   public final float z;
   public final int r;
   public final int g;
   public final int b;
   public final int a;
   public XHolder_2(
      float f,
      float f2,
      float f3,
      int n
   ) {
      this.x = f;
      this.y = f2;
      this.z = f3;
      this.a = n
            >> 24
         & 255;
      this.r = n
            >> 16
         & 255;
      this.g = n
            >> 8
         & 255;
      this.b = n
         & 255;
   }
}
