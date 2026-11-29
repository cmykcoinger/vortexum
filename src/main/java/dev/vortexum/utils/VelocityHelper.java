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


public class VelocityHelper {
   public final double velocity;
   public final double gravity;
   public final double drag;

   public VelocityHelper(double velocity, double gravity, double drag) {
      this.velocity = velocity;
      this.gravity = gravity;
      this.drag = drag;
   }

   public double velocity() {
      return this.velocity;
   }

   public double gravity() {
      return this.gravity;
   }

   public double drag() {
      return this.drag;
   }
}
