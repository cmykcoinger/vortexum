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
import net.minecraft.item.ItemStack;

public class GetremainingsecHelper {
   public final String playername;
   public final Item item;
   public final String name;
   public final long expire;
   public final long total;
   public final ItemStack stack;
   public boolean alerted;

   public GetremainingsecHelper(
      String str,
      Item item2,
      String str2,
      long time,
      long time2,
      ItemStack stack2
   ) {
      this.playername = str;
      this.item = item2;
      this.name = str2;
      this.expire = time;
      this.total = time2;
      this.stack = stack2;
      this.alerted = false;
   }

   public float getRemainingSec() {
      long time = this.expire
         - System.currentTimeMillis();
      return time
            <= 0L
         ? 0.0F
         : (float)time
            / 1000.0F;
   }

   public float getProgress() {
      long time = this.expire
         - System.currentTimeMillis();
      return time
            <= 0L
         ? 0.0F
         : Math.max(
            0.0F,
            Math.min(
               1.0F,
               (float)time
                  / (float)this.total
            )
         );
   }
}
