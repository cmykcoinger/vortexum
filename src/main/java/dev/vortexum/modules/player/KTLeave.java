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

import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventBinding;

public class KTLeave extends Module {
   public static KTLeave INSTANCE = new KTLeave();
   private boolean hasGM;
   private double lastX;
   private double lastY;
   private double lastZ;
   private KeybindSetting bind = new KeybindSetting(
      "Кнопка лива",
      -1
   );

   public KTLeave() {
      super(
         "KTLeave",
         "Позволяет ливнуть с пвп прямо в кт",
         Category.PLAYER
      );
      this.addSettings(new Setting[]{this.bind});
   }

   @EventLink
   public void onKey(
      EventBinding val
   ) {
      if (mc.player != null) {
         if (val.getKey()
            == this.bind.getKey()) {
            this.hasGM = !this.hasGM;
            if (this.hasGM) {
               this.lastX = mc.player.getX();
               this.lastY = mc.player.getY();
               this.lastZ = mc.player.getZ();
               mc.player.setPosition(mc.player.getX() + 10.0, mc.player.getY() + 10.0, mc.player.getZ() + 10.0);
            } else {
               mc.player.setPosition(this.lastX, this.lastY, this.lastZ);
            }
         }
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.hasGM = false;
   }
}
