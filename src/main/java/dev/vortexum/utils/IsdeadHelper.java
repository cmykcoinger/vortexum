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

public class IsdeadHelper {
   public final Vec3d origin;
   public final long birthTime;
   private static final long DURATION_MS = 2200L;
   public IsdeadHelper(
      Vec3d vec,
      long time
   ) {
      this.origin = vec;
      this.birthTime = time;
   }

   public boolean isDead() {
      return System.currentTimeMillis() - this.birthTime >= 2200L;
   }

   public float getProgress() {
      return Math.min(1.0F, (float)(System.currentTimeMillis() - this.birthTime) / 2200.0F);
   }

   public float getAlpha() {
      float alpha = this.getProgress();
      if (alpha
         < 0.06F) {
         return alpha
            / 0.06F;
      } else {
         return alpha
               < 0.8F
            ? 1.0F
            : 1.0F
               - (
                     alpha
                        - 0.8F
                  )
                  / 0.2F;
      }
   }
}
