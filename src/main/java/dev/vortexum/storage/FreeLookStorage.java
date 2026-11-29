package dev.vortexum.storage;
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
import dev.vortexum.utils.*;


import dev.vortexum.api.events.EventInvoker;
import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventLook;
import dev.vortexum.api.events.implement.EventRotation;
import lombok.Generated;
import net.minecraft.util.math.MathHelper;

public class FreeLookStorage implements IMinecraft {
   private static boolean active;
   private static float freeYaw;
   private static float freePitch;

   public FreeLookStorage() {
      EventInvoker.register(this);
   }

   public static boolean isActive() {
      return active;
   }

   @EventLink
   public void onLook(
      EventLook event
   ) {
      if (active) {
         this.rotateTowards(
            event.getYaw(),
            event.getPitch()
         );
         event.cancel();
      }
   }

   @EventLink
   public void onRotation(
      EventRotation event
   ) {
      if (active) {
         event.setYaw(
            freeYaw
         );
         event.setPitch(
            freePitch
         );
      } else {
         freeYaw = event.getYaw();
         freePitch = event.getPitch();
      }
   }

   private void rotateTowards(
      double d,
      double d2
   ) {
      freePitch = MathHelper.clamp(
         (float)(
            (double)freePitch
               + d2
                  * 0.15
         ),
         -90.0F,
         90.0F
      );
      freeYaw = (float)(
         (double)freeYaw
            + d
               * 0.15
      );
   }

   @Generated
   public static void setActive(
      boolean flag
   ) {
      active = flag;
   }

   @Generated
   public static float getFreeYaw() {
      return freeYaw;
   }

   @Generated
   public static float getFreePitch() {
      return freePitch;
   }

   @Generated
   public static void setFreeYaw(
      float f
   ) {
      freeYaw = f;
   }

   @Generated
   public static void setFreePitch(
      float f
   ) {
      freePitch = f;
   }
}
