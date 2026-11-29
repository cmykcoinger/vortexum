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


import net.minecraft.entity.Entity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Vec3d;

public class PointsHelper {
   public final Vec3d[] points;
   public final BlockHitResult blockHit;
   public final Vec3d hitPos;
   public final Entity entityHit;
   public final Vec3d entityHitPos;

   public PointsHelper(Vec3d[] points, BlockHitResult blockHit, Vec3d hitPos, Entity entityHit, Vec3d entityHitPos) {
      this.points = points;
      this.blockHit = blockHit;
      this.hitPos = hitPos;
      this.entityHit = entityHit;
      this.entityHitPos = entityHitPos;
   }

   public Vec3d[] points() {
      return this.points;
   }

   public BlockHitResult blockHit() {
      return this.blockHit;
   }

   public Vec3d hitPos() {
      return this.hitPos;
   }

   public Entity entityHit() {
      return this.entityHit;
   }

   public Vec3d entityHitPos() {
      return this.entityHitPos;
   }
}
