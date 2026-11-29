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


import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class GetmultiplierHelper implements IMinecraft {
   public float getMultiplier(
      LivingEntity entity
   ) {
      return this.getDistanceToEdge(
               entity
            )
            <= 0.9
         ? 0.93F
         : 1.0F;
   }

   private double getDistanceToEdge(
      LivingEntity entity
   ) {
      Vec3d vec = mc.player
         .getEyePos();
      double dist = MathHelper.clamp(
         vec.x,
         entity.getBoundingBox()
            .minX,
         entity.getBoundingBox()
            .maxX
      );
      double dist2 = MathHelper.clamp(
         vec.z,
         entity.getBoundingBox()
            .minZ,
         entity.getBoundingBox()
            .maxZ
      );
      return Math.hypot(
         vec.x
            - dist,
         vec.z
            - dist2
      );
   }
}
