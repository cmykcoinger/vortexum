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


public class DurationHolder_1 {
   public long duration;
   public long time;
   public long ticksExisted;
   public Runnable runnable;
   public boolean condition;
   public ClientOption_BSfnhH93 mode;

   public DurationHolder_1(
      long time2,
      Runnable val,
      boolean flag
   ) {
      this.mode = ClientOption_BSfnhH93.TIME;
      this.duration = time2;
      this.runnable = val;
      this.time = System.currentTimeMillis();
      this.condition = flag;
   }

   public DurationHolder_1(
      ClientOption_BSfnhH93 val,
      int n,
      Runnable val2,
      boolean flag
   ) {
      this.mode = val;
      this.runnable = val2;
      this.time = (long)n;
      this.condition = flag;
   }
}
