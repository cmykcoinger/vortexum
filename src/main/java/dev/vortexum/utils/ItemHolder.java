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

public class ItemHolder {
   public final Item item;
   public final int count;
   public final boolean isheal;
   public ItemHolder(
      Item item2,
      int n,
      boolean flag
   ) {
      this.item = item2;
      this.count = n;
      this.isheal = flag;
   }
}
