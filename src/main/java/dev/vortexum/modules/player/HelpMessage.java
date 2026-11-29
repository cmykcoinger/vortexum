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

public class HelpMessage extends Module {
   public static HelpMessage INSTANCE = new HelpMessage();
   private final KeybindSetting bind = new KeybindSetting(
      "Бинд",
      -1
   );

   public HelpMessage() {
      super(
         "HelpMessage",
         "Отправляет координаты в глобальный чат",
         Category.PLAYER
      );
      this.addSettings(new Setting[]{this.bind});
   }

   @EventLink
   public void onBinding(
      EventBinding val
   ) {
      if (mc.player != null && mc.getNetworkHandler() != null && mc.currentScreen == null) {
         if (val.getKey()
            == this.bind.getKey()) {
            int n = mc.player
               .getBlockX();
            int n2 = mc.player
               .getBlockY();
            int n3 = mc.player
               .getBlockZ();
            mc.getNetworkHandler()
               .sendChatMessage(
                  "! "
                     + n
                     + " "
                     + n2
                     + " "
                     + n3
               );
         }
      }
   }
}
