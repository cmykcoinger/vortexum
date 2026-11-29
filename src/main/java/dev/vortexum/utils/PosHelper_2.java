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

public class PosHelper_2 {
   public final Vec3d pos;
   public final long spawnTime;
   public final float spinSeed;
   public final float sideYaw;

   public PosHelper_2(Vec3d pos, long spawnTime, float spinSeed, float sideYaw) {
      this.pos = pos;
      this.spawnTime = spawnTime;
      this.spinSeed = spinSeed;
      this.sideYaw = sideYaw;
   }

   public Vec3d pos() {
      return this.pos;
   }

   public long spawnTime() {
      return this.spawnTime;
   }

   public float spinSeed() {
      return this.spinSeed;
   }

   public float sideYaw() {
      return this.sideYaw;
   }
}
