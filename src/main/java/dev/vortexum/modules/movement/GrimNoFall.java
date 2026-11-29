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
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;

public class GrimNoFall extends Module {
   public static GrimNoFall INSTANCE = new GrimNoFall();

   public GrimNoFall() {
      super("GrimNoFall", Category.MOVEMENT);
   }

   @EventLink
   public void onUpdate(
      EventUpdate val
   ) {
      if (mc.player != null && mc.getNetworkHandler() != null) {
         if (!mc.player.isOnGround() && mc.player.fallDistance > 1.0F) {
            mc.getNetworkHandler()
               .sendPacket(
                  new Full(
                     mc.player.getX(),
                     mc.player.getY() + 1.0E-9,
                     mc.player.getZ(),
                     mc.player.getYaw(),
                     mc.player.getPitch(),
                     true,
                     false
                  )
               );
            mc.player.onLanding();
         }
      }
   }
}
