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

public class CenterHelper {
   public final BlockPos center;
   public final long runAt;

   public CenterHelper(BlockPos center, long runAt) {
      this.center = center;
      this.runAt = runAt;
   }

   public BlockPos center() {
      return this.center;
   }

   public long runAt() {
      return this.runAt;
   }
}
