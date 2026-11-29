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
import dev.vortexum.api.events.implement.EventUpdate;
import dev.vortexum.mixin.ILivingEntity;

public class NoJumpDelay extends Module {
   public static NoJumpDelay INSTANCE = new NoJumpDelay();

   public NoJumpDelay() {
      super(
         "NoJumpDelay",
         "Убирает задержку на прыжок",
         Category.PLAYER
      );
   }

   @EventLink
   public void onEvent(
      EventUpdate val
   ) {
      if (mc.player != null && mc.world != null) {
         ((ILivingEntity)mc.player).setJumpingCooldown(0);
      }
   }
}
