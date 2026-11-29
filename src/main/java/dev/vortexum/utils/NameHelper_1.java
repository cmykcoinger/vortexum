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

public class NameHelper_1 {
   public final String name;
   public final BlockPos pos;

   public NameHelper_1(String name, BlockPos pos) {
      this.name = name;
      this.pos = pos;
   }

   public String name() {
      return this.name;
   }

   public BlockPos pos() {
      return this.pos;
   }
}
