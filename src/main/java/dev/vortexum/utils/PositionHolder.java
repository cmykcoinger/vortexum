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

public class PositionHolder {
   public final Vec3d position;
   public final float bodyYaw;
   public final float netHeadYaw;
   public final float headPitch;
   public final float limbSwing;
   public final float limbSwingAmount;
   public final boolean sneaking;
   public final float height;
   public final long startTime;
   public PositionHolder(
      Vec3d vec,
      float f,
      float f2,
      float f3,
      float f4,
      float f5,
      boolean flag,
      float f6,
      long time
   ) {
      this.position = vec;
      this.bodyYaw = f;
      this.netHeadYaw = f2;
      this.headPitch = f3;
      this.limbSwing = f4;
      this.limbSwingAmount = f5;
      this.sneaking = flag;
      this.height = f6;
      this.startTime = time;
   }
}
