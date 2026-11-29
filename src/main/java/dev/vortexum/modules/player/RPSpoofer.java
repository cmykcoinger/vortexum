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
import dev.vortexum.api.events.implement.EventPacket;
import java.util.UUID;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;

public class RPSpoofer extends Module {
   public static RPSpoofer INSTANCE = new RPSpoofer();

   public RPSpoofer() {
      super(
         "RPSpoofer",
         "Убирает ресурс-пак сервера",
         Category.PLAYER
      );
   }

   @EventLink
   public void onReceivePacket(
      EventPacket val
   ) {
      if (val.getPacket() instanceof ResourcePackSendS2CPacket val2
         && (this.isEnable() || GetconnectionsHelper.shouldBypassResourcePacks())) {
         UUID uuid = val2.id();
         mc.getNetworkHandler()
            .sendPacket(
               new ResourcePackStatusC2SPacket(
                  uuid,
                  Status.ACCEPTED
               )
            );
         mc.getNetworkHandler()
            .sendPacket(
               new ResourcePackStatusC2SPacket(
                  uuid,
                  Status.SUCCESSFULLY_LOADED
               )
            );
         val.setCancelled(
            true
         );
      }
   }
}
