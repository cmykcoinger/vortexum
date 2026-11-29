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
import net.minecraft.world.World;

public final class SpawnHelper {
   private SpawnHelper() {
   }

   public static void spawn(
      LivingEntity entity
   ) {
      if (entity
         != null) {
         World val = entity.getWorld();
         if (val
               != null
            && val.isClient
            )
          {
            double x = entity.getX();
            double x2 = entity.getY()
               + (double)entity.getHeight()
                  * 0.5;
            double x3 = entity.getZ();
            float width = Math.max(
               0.4F,
               entity.getWidth()
            );
            int i = entity.getId();

            for (int i2 = 0;
               i2
                  < 17;
               i2++
            ) {
               double x4 = (
                     Math.random() - 0.5
                  )
                  * (double)entity.getWidth();
               double x5 = Math.random()
                  * (double)entity.getHeight();
               double x6 = (
                     Math.random() - 0.5
                  )
                  * (double)entity.getWidth();
               val.addParticle(
                  RegisterHelper.REVIVE,
                  x
                     + x4,
                  x2
                     + x5,
                  x3
                     + x6,
                  (double)width,
                  (double)i,
                  0.0
               );
            }

            for (int i3 = 0;
               i3
                  < 99;
               i3++
            ) {
               double x7 = 0.32;
               double x8 = (
                     Math.random() - 0.5
                  )
                  * x7;
               double x9 = Math.random()
                  * 0.22;
               double x10 = (
                     Math.random() - 0.5
                  )
                  * x7;
               val.addParticle(
                  RegisterHelper.REVIVE_SPARK,
                  x,
                  x2,
                  x3,
                  (double)i,
                  x8,
                  x9
               );
            }
         }
      }
   }
}
