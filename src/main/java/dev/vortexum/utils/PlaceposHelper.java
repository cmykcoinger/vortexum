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

public class PlaceposHelper {
   public final BlockPos placePos;
   public final int ticksToImpact;

   public PlaceposHelper(BlockPos placePos, int ticksToImpact) {
      this.placePos = placePos;
      this.ticksToImpact = ticksToImpact;
   }

   public BlockPos placePos() {
      return this.placePos;
   }

   public int ticksToImpact() {
      return this.ticksToImpact;
   }
}
