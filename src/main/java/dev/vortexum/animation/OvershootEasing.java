package dev.vortexum.animation;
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
import dev.vortexum.utils.*;


import lombok.Generated;

public abstract class OvershootEasing implements Easing {
   public static final float DEFAULT_OVERSHOOT = 1.70158F;
   private float overshoot;

   public OvershootEasing() {
      this(1.70158F);
   }

   public OvershootEasing(
      float f
   ) {
      this.overshoot = f;
   }

   @Generated
   public void setOvershoot(
      float f
   ) {
      this.overshoot = f;
   }

   @Generated
   public float getOvershoot() {
      return this.overshoot;
   }
}
