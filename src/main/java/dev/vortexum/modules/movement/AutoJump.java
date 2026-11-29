package dev.vortexum.modules.movement;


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
import dev.vortexum.modules.combat.Aura;

import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventUpdate;

public class AutoJump extends Module {
   public static AutoJump INSTANCE = new AutoJump();

   public AutoJump() {
      super(
         "AutoJump",
         "Прыгает автоматически при ауре",
         Category.MOVEMENT
      );
   }

   @EventLink
   public void onUpdate(
      EventUpdate val2
   ) {
      if (mc.player != null && mc.world != null) {
         Aura val = ModuleManager.aura;
         if (val
               != null
            && val.isEnable()
            )
          {
            if (val.getTarget()
                  != null
               && mc.player.isOnGround()) {
               mc.player.jump();
            }
         }
      }
   }
}
