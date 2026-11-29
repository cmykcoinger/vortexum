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

public abstract class BackOutEasing implements Easing {
   private float amplitude;
   private float period;

   public BackOutEasing(
      float f,
      float f2
   ) {
      this.amplitude = f;
      this.period = f2;
   }

   public BackOutEasing() {
      this(-1.0F, 0.0F);
   }

   @Generated
   public void setAmplitude(
      float f
   ) {
      this.amplitude = f;
   }

   @Generated
   public void setPeriod(
      float f
   ) {
      this.period = f;
   }

   @Generated
   public float getAmplitude() {
      return this.amplitude;
   }

   @Generated
   public float getPeriod() {
      return this.period;
   }
}
