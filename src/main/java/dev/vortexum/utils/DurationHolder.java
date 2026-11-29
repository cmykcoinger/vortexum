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


public class DurationHolder {
   public long duration;
   public long time;
   public long reflection;
   public Runnable runnable;
   public boolean condition;

   public DurationHolder(
      long time2,
      long time3,
      Runnable val
   ) {
      this.duration = time2;
      this.reflection = time3;
      this.runnable = val;
      this.time = System.currentTimeMillis();
      this.condition = true;
   }

   public DurationHolder(
      long time2,
      long time3,
      Runnable val,
      boolean flag
   ) {
      this.duration = time2;
      this.reflection = time3;
      this.runnable = val;
      this.time = System.currentTimeMillis();
      this.condition = flag;
   }

   public DurationHolder(
      long time2,
      Runnable val
   ) {
      this.duration = time2;
      this.reflection = 20L;
      this.runnable = val;
      this.time = System.currentTimeMillis();
      this.condition = true;
   }

   public DurationHolder(
      long time2,
      Runnable val,
      boolean flag
   ) {
      this.duration = time2;
      this.reflection = 20L;
      this.runnable = val;
      this.time = System.currentTimeMillis();
      this.condition = flag;
   }
}
