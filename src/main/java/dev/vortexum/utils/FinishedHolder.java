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


public class FinishedHolder {
   public final boolean finished;
   public final long[] packed;

   public FinishedHolder(boolean var1, long[] var2) {
      this.finished = var1;
      this.packed = var2;
   }
}
