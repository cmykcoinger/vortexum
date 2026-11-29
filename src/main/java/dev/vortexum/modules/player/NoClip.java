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
import net.minecraft.client.network.ClientPlayNetworkHandler;

public class NoClip extends Module {
   public static NoClip INSTANCE = new NoClip();

   public NoClip() {
      super("NoClip", Category.PLAYER);
   }

   @EventLink
   public void onUpdate(
      EventUpdate val
   ) {
      if (mc.player != null) {
         if (mc.player.age % 35 == 0) {
            ClientPlayNetworkHandler var10000 = mc.player.networkHandler;
            var10000.sendChatMessage("/gmsp");
         } else if (mc.player.age % 35
            == 2) {
            ClientPlayNetworkHandler var2 = mc.player.networkHandler;
            var2.sendChatMessage("/gms");
         }
      }
   }
}
