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


public final class XHolder {
   public final float x;
   public final float y;
   public final float alphaMultiplier;

   public XHolder(
      float f,
      float f2,
      float f3
   ) {
      this.x = f;
      this.y = f2;
      this.alphaMultiplier = f3;
   }
}
