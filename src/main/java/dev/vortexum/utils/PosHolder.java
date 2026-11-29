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

public class PosHolder {
   public final Vec3d pos;
   public final long timestamp;
   public final float ageSec;
   public PosHolder(
      Vec3d vec,
      long time,
      float f
   ) {
      this.pos = vec;
      this.timestamp = time;
      this.ageSec = f;
   }
}
