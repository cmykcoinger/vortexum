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


public class XHolder_4 {
   public double x;
   public double y;
   public double z;
   public float vx;
   public float vy;
   public float vz;
   public float rotX;
   public float rotY;
   public float rotZ;
   public float rotSpeedX;
   public float rotSpeedY;
   public float rotSpeedZ;
   public float wobblePhase;
   public float wobbleOffset;
   public float renderAlpha;
   public int life;
   public int maxLife;
   public XHolder_4(
      double d,
      double d2,
      double d3,
      float f,
      float f2,
      float f3,
      float f4,
      float f5,
      float f6,
      float f7,
      float f8,
      float f9,
      int n,
      float f10,
      float f11
   ) {
      this.x = d;
      this.y = d2;
      this.z = d3;
      this.vx = f;
      this.vy = f2;
      this.vz = f3;
      this.rotX = f4;
      this.rotY = f5;
      this.rotZ = f6;
      this.rotSpeedX = f7;
      this.rotSpeedY = f8;
      this.rotSpeedZ = f9;
      this.life = this.maxLife = n;
      this.wobblePhase = f10;
      this.wobbleOffset = f11;
   }
}
