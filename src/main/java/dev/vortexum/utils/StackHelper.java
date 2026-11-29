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

public class StackHelper {
   public final ItemStack stack;
   public final Vec3d pos;
   public final int ticks;

   public StackHelper(ItemStack stack, Vec3d pos, int ticks) {
      this.stack = stack;
      this.pos = pos;
      this.ticks = ticks;
   }

   public ItemStack stack() {
      return this.stack;
   }

   public Vec3d pos() {
      return this.pos;
   }

   public int ticks() {
      return this.ticks;
   }
}
