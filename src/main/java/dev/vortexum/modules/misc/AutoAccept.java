package dev.vortexum.modules.misc;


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

import dev.vortexum.Vortexum;
import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventPacket;
import java.util.Locale;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;

public class AutoAccept extends Module {
   public static AutoAccept INSTANCE = new AutoAccept();
   private final BooleanSetting onlyFriend = new BooleanSetting(
      "Только друзья",
      false
   );

   public AutoAccept() {
      super(
         "AutoAccept",
         "Автоматически принимает телепорт",
         Category.MISC
      );
      this.addSettings(new Setting[]{this.onlyFriend});
   }

   @EventLink
   public void onEvent(
      EventPacket val
   ) {
      if (mc.player != null && mc.world != null) {
         if (val.getType()
            == EventPacket.Type.RECEIVE) {
            if (val.getPacket() instanceof GameMessageS2CPacket val2
               )
             {
               String str = val2.content()
                  .getString()
                  .toLowerCase(Locale.ROOT);
               if (str.contains(
                     "телепортироваться"
                  )
                  || str.contains(
                     "has requested teleport"
                  )
                  || str.contains(
                     "просит к вам телепортироваться"
                  )) {
                  if (this.onlyFriend.isState()) {
                     boolean flag = false;
                     if (Vortexum.INSTANCE.friendStorage != null) {
                        for (String str2 : Vortexum.INSTANCE
                           .friendStorage
                           .getFriends()) {
                           if (str.contains(
                              str2.toLowerCase(
                                 Locale.ROOT
                              )
                           )) {
                              flag = true;
                              break;
                           }
                        }
                     }

                     if (!flag
                        )
                      {
                        return;
                     }
                  }

                  mc.player
                     .networkHandler
                     .sendChatCommand(
                        "tpaccept"
                     );
               }
            }
         }
      }
   }
}
