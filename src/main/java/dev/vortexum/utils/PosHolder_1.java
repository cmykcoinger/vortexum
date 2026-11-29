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

public class PosHolder_1 {
   public Vec3d pos;
   public double distance;
   public double score;
   public PosHolder_1(
      Vec3d vec,
      double d,
      double d2
   ) {
      this.pos = vec;
      this.distance = d;
      this.score = d2;
   }
}
