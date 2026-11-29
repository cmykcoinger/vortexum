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

public class ResetHelper_6 {
   public long lastMS = System.currentTimeMillis();

   public void reset() {
      this.lastMS = System.currentTimeMillis();
   }

   public boolean isReached(
      long time
   ) {
      return System.currentTimeMillis() - this.lastMS
         > time;
   }

   public void setLastMS(
      long time
   ) {
      this.lastMS = System.currentTimeMillis()
         + time;
   }

   public void setTime(
      long time
   ) {
      this.lastMS = time;
   }

   public long getTime() {
      return System.currentTimeMillis() - this.lastMS;
   }

   public boolean isRunning() {
      return System.currentTimeMillis() - this.lastMS <= 0L;
   }

   public boolean hasTimeElapsed() {
      return this.lastMS < System.currentTimeMillis();
   }

   public boolean hasTimeElapsed2(
      long time
   ) {
      return System.currentTimeMillis() - this.lastMS
         >= time;
   }

   @Generated
   public long getLastMS() {
      return this.lastMS;
   }
}
