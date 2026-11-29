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


import net.minecraft.util.math.Vec3d;

public class PosHelper_3 {
   public final Vec3d pos;
   public final long startTimeMs;

   public PosHelper_3(Vec3d pos, long startTimeMs) {
      this.pos = pos;
      this.startTimeMs = startTimeMs;
   }

   public Vec3d pos() {
      return this.pos;
   }

   public long startTimeMs() {
      return this.startTimeMs;
   }
}
