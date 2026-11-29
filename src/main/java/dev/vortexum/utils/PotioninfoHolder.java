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


public class PotioninfoHolder {
   public DisplaynameType potionInfo;
   public double lastX;
   public double lastY;
   public double lastZ;

   public PotioninfoHolder(
      DisplaynameType val,
      double d,
      double d2,
      double d3
   ) {
      this.potionInfo = val;
      this.lastX = d;
      this.lastY = d2;
      this.lastZ = d3;
   }
}
