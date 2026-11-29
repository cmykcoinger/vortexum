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


import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;

public class PosHelper {
   public final Vec3d pos;
   public final float seconds;
   public final ItemStack stack;

   public PosHelper(Vec3d pos, float seconds, ItemStack stack) {
      this.pos = pos;
      this.seconds = seconds;
      this.stack = stack;
   }

   public Vec3d pos() {
      return this.pos;
   }

   public float seconds() {
      return this.seconds;
   }

   public ItemStack stack() {
      return this.stack;
   }
}
