package dev.vortexum.modules.player;


import dev.vortexum.core.Module;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


public class ItemScroller extends Module {
   public static ItemScroller INSTANCE = new ItemScroller();
   public final NumberSetting delay = new NumberSetting("Задержка", 50.0F, 0.0F, 200.0F, 1.0F);
   private long lastQuickMoveAt;

   public ItemScroller() {
      super("ItemScroller", "Убирает задержку перемещения предметов", Category.PLAYER);
      this.addSettings(new Setting[]{this.delay});
   }

   public boolean canQuickMove() {
      long val = System.currentTimeMillis();
      if (val
            - this.lastQuickMoveAt
         < (long)this.delay.get()) {
         return false;
      } else {
         this.lastQuickMoveAt = val;
         return true;
      }
   }

   public void resetTimer() {
      this.lastQuickMoveAt = 0L;
   }

   @Override
   public void onDisable() {
      this.resetTimer();
      super.onDisable();
   }
}
