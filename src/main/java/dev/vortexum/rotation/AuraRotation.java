package dev.vortexum.rotation;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public abstract class AuraRotation implements IMinecraft {
   public Vec2f rotate = Vec2f.ZERO;

   public abstract void updateRotations(LivingEntity var1);

   public static Vec2f correctRotation(
      float y,
      float f
   ) {
      if ((
            y
                  != -90.0F
               || f
                  != 90.0F
         )
         && y
            != -180.0F) {
         float yaw = MouseGCD.getGCD();
         y -= y
            % yaw;
         f -= f
            % yaw;
         return new Vec2f(
            y,
            f
         );
      } else {
         return new Vec2f(mc.player.getYaw(), mc.player.getPitch());
      }
   }

   protected boolean shouldUseElytraPredict(
      LivingEntity entity
   ) {
      return mc.player != null
            && entity
               != null
            && mc.player.isGliding()
            && entity.isGliding()
            && ModuleManager.elytraTarget != null
            && ModuleManager.elytraTarget.isEnable()
         ? GetsmartpredictedpositionHelper.shouldOvertake(
            entity
         )
         : false;
   }

   protected int getElytraPredictTicks() {
      return ModuleManager.elytraTarget == null ? 0 : Math.max(0, ModuleManager.elytraTarget.predictValue.getValue().intValue());
   }

   public static Vec3d getPredictedPoint(
      LivingEntity entity,
      Vec3d vec
   ) {
      return mc.player != null
            && entity
               != null
            && mc.player.isGliding()
            && entity.isGliding()
            && ModuleManager.elytraTarget != null
            && ModuleManager.elytraTarget.isEnable()
            && GetsmartpredictedpositionHelper.shouldOvertake(
               entity
            )
         ? GetsmartpredictedpositionHelper.getElytraAimPoint(
            entity,
            vec
         )
         : vec;
   }

   protected Box getPredictedBox(
      LivingEntity entity
   ) {
      Box box = entity.getBoundingBox();
      if (!this.shouldUseElytraPredict(
         entity
      )) {
         return box;
      } else {
         Vec3d vec = box.getCenter();
         Vec3d vec2 = getPredictedPoint(
            entity,
            vec
         );
         return box.offset(
            vec2.subtract(
               vec
            )
         );
      }
   }
}
