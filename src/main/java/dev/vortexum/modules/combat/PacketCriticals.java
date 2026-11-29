package dev.vortexum.modules.combat;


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
import dev.vortexum.api.events.implement.EventAttackEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;

public class PacketCriticals extends Module {
   public static PacketCriticals INSTANCE = new PacketCriticals();

   public PacketCriticals() {
      super("PacketCriticals", Category.COMBAT);
   }

   @EventLink
   public void onAttack(
      EventAttackEntity val
   ) {
      if (mc.player != null && mc.world != null) {
         boolean flag = GetaicooldownHelper.isInCobweb();
         double d = mc.player
            .getX();
         double d2 = mc.player
            .getY();
         double d3 = mc.player
            .getZ();
         if (flag
            )
          {
            mc.player
               .networkHandler
               .sendPacket(
                  new PositionAndOnGround(
                     d,
                     d2
                        + 0.003,
                     d3,
                     false,
                     false
                  )
               );
            mc.player
               .networkHandler
               .sendPacket(
                  new PositionAndOnGround(
                     d,
                     d2,
                     d3,
                     false,
                     false
                  )
               );
         }
      }
   }
}
