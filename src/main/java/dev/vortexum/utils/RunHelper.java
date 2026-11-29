package dev.vortexum.utils;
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
import dev.vortexum.storage.*;



public class RunHelper extends Thread {
   public final DiscordManager this$0;

   public RunHelper(DiscordManager var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      this.setName("Discord-RPC");

      try {
         while (this.this$0.running) {
            IClientAction_GmJQLvIQ.INSTANCE.Discord_RunCallbacks();
            Thread.sleep(15000L);
         }
      } catch (Exception var2) {
         this.this$0.stopRPC();
      }

      super.run();
   }
}
