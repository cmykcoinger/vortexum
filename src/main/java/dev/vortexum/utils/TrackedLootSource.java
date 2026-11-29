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

public class TrackedLootSource {
   public final BlockPos pos;
   public final LootSourceType type;
   public final boolean isLooted;

   public TrackedLootSource(BlockPos pos, LootSourceType type, boolean isLooted) {
      this.pos = pos;
      this.type = type;
      this.isLooted = isLooted;
   }

   public BlockPos pos() {
      return this.pos;
   }

   public LootSourceType type() {
      return this.type;
   }

   public boolean isLooted() {
      return this.isLooted;
   }
}
