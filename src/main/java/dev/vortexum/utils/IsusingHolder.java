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

public class IsusingHolder {
   public boolean isUsing = false;
   public ItemStack lastUsedStack = null;
   public long useStartTime = 0L;
   public int lastPearlCount = 0;

   public IsusingHolder() {
   }
}
