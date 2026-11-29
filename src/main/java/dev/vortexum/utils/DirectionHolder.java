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

public class DirectionHolder {
   public final Vec3d direction;
   public final float spread;
   public final float swirlAmount;
   public final float rotationScale;
   public final float timeScale;
   public final float progressOffset;
   public final int color;

   public DirectionHolder(
      Vec3d vec,
      float f,
      float f2,
      float f3,
      float f4,
      float f5,
      int n
   ) {
      this.direction = vec;
      this.spread = f;
      this.swirlAmount = f2;
      this.rotationScale = f3;
      this.timeScale = f4;
      this.progressOffset = f5;
      this.color = n;
   }
}
