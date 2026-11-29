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


import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class EntityHelper {
   public final Entity entity;
   public final Vec3d hitPos;

   public EntityHelper(Entity entity, Vec3d hitPos) {
      this.entity = entity;
      this.hitPos = hitPos;
   }

   public Entity entity() {
      return this.entity;
   }

   public Vec3d hitPos() {
      return this.hitPos;
   }
}
