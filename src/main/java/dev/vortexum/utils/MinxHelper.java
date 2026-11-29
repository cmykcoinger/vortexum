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


public class MinxHelper {
   public final float minX;
   public final float minY;
   public final float maxX;
   public final float maxY;

   public MinxHelper(float minX, float minY, float maxX, float maxY) {
      this.minX = minX;
      this.minY = minY;
      this.maxX = maxX;
      this.maxY = maxY;
   }

   public float minX() {
      return this.minX;
   }

   public float minY() {
      return this.minY;
   }

   public float maxX() {
      return this.maxX;
   }

   public float maxY() {
      return this.maxY;
   }

   public float centerX() {
      return (this.minX + this.maxX) * 0.5F;
   }

   public float centerY() {
      return (this.minY + this.maxY) * 0.5F;
   }

}
