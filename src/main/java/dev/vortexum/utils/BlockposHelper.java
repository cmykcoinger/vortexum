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


import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class BlockposHelper {
   public final BlockPos blockPos;
   public final Vec3d pos;
   public final long endTime;

   public BlockposHelper(BlockPos blockPos, Vec3d pos, long endTime) {
      this.blockPos = blockPos;
      this.pos = pos;
      this.endTime = endTime;
   }

   public BlockPos blockPos() {
      return this.blockPos;
   }

   public Vec3d pos() {
      return this.pos;
   }

   public long endTime() {
      return this.endTime;
   }
}
