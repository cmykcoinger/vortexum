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


import java.util.List;
import net.minecraft.util.math.Vec3d;

public class OriginHolder {
   public final Vec3d origin;
   public final long startTime;
   public final float baseRotation;
   public final List<DirectionHolder> particles;
   public final List<RadiusxHolder> orbitLines;

   public OriginHolder(
      Vec3d vec,
      long time,
      float f,
      List<DirectionHolder> direction,
      List<RadiusxHolder> list
   ) {
      this.origin = vec;
      this.startTime = time;
      this.baseRotation = f;
      this.particles = direction;
      this.orbitLines = list;
   }
}
