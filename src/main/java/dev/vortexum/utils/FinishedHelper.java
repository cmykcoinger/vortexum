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


import lombok.Generated;

public class FinishedHelper {
   private long millis;

   public FinishedHelper() {
      this.reset();
   }

   public boolean finished(
      float f
   ) {
      return (float)System.currentTimeMillis()
            - f
         >= (float)this.millis;
   }

   public boolean finished(
      long time
   ) {
      return System.currentTimeMillis() - this.millis
         >= time;
   }

   public boolean isReached(
      long time
   ) {
      return System.currentTimeMillis() - this.millis
         > time;
   }

   public void reset() {
      this.millis = System.currentTimeMillis();
   }

   public long getElapsedTime() {
      return System.currentTimeMillis() - this.millis;
   }

   @Generated
   public long getMillis() {
      return this.millis;
   }

   @Generated
   public void setMillis(
      long time
   ) {
      this.millis = time;
   }
}
