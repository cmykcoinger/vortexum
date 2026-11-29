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
import net.minecraft.screen.slot.Slot;

public class PriceperitemHelper {
   public final Slot slot;
   public final ItemStack stack;
   public final long price;
   public PriceperitemHelper(
      Slot val,
      ItemStack stack2,
      long time
   ) {
      this.slot = val;
      this.stack = stack2;
      this.price = time;
   }

   public double pricePerItem() {
      return (double)this.price / (double)Math.max(1, this.stack.getCount());
   }
}
