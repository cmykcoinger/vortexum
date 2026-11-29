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

public final class PitchHolder {
   public final float pitch;
   public final double distanceToTarget;
   public final int ticks;
   public final Vec3d landingPos;

   public PitchHolder(
      float f,
      double d,
      int n,
      Vec3d vec
   ) {
      this.pitch = f;
      this.distanceToTarget = d;
      this.ticks = n;
      this.landingPos = vec;
   }
}
