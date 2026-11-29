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


import net.minecraft.util.math.MathHelper;

public class ShouldremoveHelper {
   public final float x;
   public final float y;
   public final float z;
   public final long startTime;
   public final int maxLife;
   public final int baseColor;
   public ShouldremoveHelper(
      float f,
      float f2,
      float f3,
      int n,
      int n2
   ) {
      this.x = f;
      this.y = f2;
      this.z = f3;
      this.startTime = System.currentTimeMillis();
      this.maxLife = n;
      this.baseColor = n2;
   }

   public boolean shouldRemove() {
      return System.currentTimeMillis() - this.startTime >= (long)this.maxLife;
   }

   public float getTimeProgress() {
      return MathHelper.clamp((float)(System.currentTimeMillis() - this.startTime) / (float)this.maxLife, 0.0F, 1.0F);
   }

   public int getColor(
      float f
   ) {
      int color = (int)(
         (float)(
               this.baseColor >> 24
                  & 255
            )
            * (
               1.0F
                  - f
            )
      );
      color = Math.max(
         0,
         Math.min(
            255,
            color
         )
      );
      return color
            << 24
         | this.baseColor & 16777215;
   }
}
