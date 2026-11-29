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


public class CloneHelper implements Cloneable {
   public boolean enabled;
   public int transX;
   public int transY;
   public int x;
   public int y;
   public int width;
   public int height;

   public CloneHelper() {
   }

   public CloneHelper clone() {
      try {
         return (CloneHelper)super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new AssertionError(var2);
      }
   }
}
