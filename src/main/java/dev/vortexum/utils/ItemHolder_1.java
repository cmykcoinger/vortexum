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


import net.minecraft.item.Item;

public class ItemHolder_1 {
   public final Item item;
   public final boolean isheal;
   public final long time;
   public ItemHolder_1(
      Item item2,
      boolean flag,
      long time2
   ) {
      this.item = item2;
      this.isheal = flag;
      this.time = time2;
   }
}
