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

public class IscustomHelper {
   public final String moduleName;
   public final String categoryIcon;
   public final boolean enabled;
   public final String customText;
   public final ItemStack itemStack;
   public final long startTime;

   public IscustomHelper(
      String str,
      String str2,
      boolean flag,
      String str3,
      ItemStack stack,
      long time
   ) {
      this.moduleName = str;
      this.categoryIcon = str2;
      this.enabled = flag;
      this.customText = str3;
      this.itemStack = stack;
      this.startTime = time;
   }

   public boolean isCustom() {
      return this.customText != null && !this.customText.isEmpty();
   }

   public boolean hasItemIcon() {
      return this.itemStack != null && !this.itemStack.isEmpty();
   }
}
