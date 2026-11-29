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

import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventUpdate;
import net.minecraft.entity.effect.StatusEffects;

public class Sprint extends Module {
   public static Sprint INSTANCE = new Sprint();
   private static long pauseEndTime = 0L;

   public Sprint() {
      super("Sprint", Category.MOVEMENT);
      String var1 = "Sprint";
   }

   @EventLink
   public void onEvent(
      EventUpdate val2
   ) {
      if (mc.player != null) {
         if (System.currentTimeMillis() >= pauseEndTime) {
            mc.options.sprintKey.setPressed(false);
            boolean flag = FreeCam.INSTANCE
                  != null
               && FreeCam.INSTANCE.isEnable();
            mc.player
               .setSprinting(
                  !flag
                     && (!mc.player.isTouchingWater() || mc.player.isSubmergedInWater())
                     && !mc.player.isGliding()
                     && ((float)mc.player.getHungerManager().getFoodLevel() > 6.0F || mc.player.getAbilities().allowFlying)
                     && !mc.player.hasStatusEffect(StatusEffects.BLINDNESS)
                     && !mc.player.isUsingItem()
                     && (!mc.player.hasVehicle() || mc.player.getVehicle().canSprintAsVehicle() && mc.player.getVehicle().isLogicalSideForUpdatingMovement())
                     && (!mc.player.shouldSlowDown() || mc.player.isSubmergedInWater())
                     && mc.player.input.hasForwardMovement()
                     && !mc.player.horizontalCollision
                     && !mc.player.collidedSoftly
               );
         }
      }
   }

   @Override
   public void onDisable() {
      if (mc.player != null) {
         mc.player.setSprinting(false);
         mc.options.sprintKey.setPressed(false);
      }

      super.onDisable();
   }

   public static void pushPause(
      long val
   ) {
      pauseEndTime = System.currentTimeMillis()
         + val;
   }

   public static void pushPause(
      int val
   ) {
      pauseEndTime = System.currentTimeMillis()
         + (long)val;
   }

   public static void popPause() {
      pauseEndTime = 0L;
   }

   public static boolean isSprinting() {
      return mc.player != null && mc.player.isSprinting();
   }

   public boolean shouldKeepSprintInWater() {
      return false;
   }
}
