package dev.vortexum.discord;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


import lombok.Generated;

public class DiscordManager implements IMinecraft {
   private RunHelper discordDaemonThread;
   public boolean running;
   public static NativeLargeimagekeyLargeimagetextStruct discordRichPresence = new NativeLargeimagekeyLargeimagetextStruct();
   public static IClientAction_GmJQLvIQ discordRPC = null;

   private void cppInit() {
      //this.discordDaemonThread = new RunHelper(this);
      //this.running = true;
   }

   public void init() {
      this.cppInit();
      NativeDisconnectedJoinrequestStruct val = new BuildHelper()
         .build();
      IClientAction_GmJQLvIQ.INSTANCE
         .Discord_Initialize(
            ApplicationidHelper.applicationId(),
            val,
            true,
            ""
         );
      discordRichPresence.startTimestamp = System.currentTimeMillis() / 1000L;
      this.applyPresence();
      discordRPC.Discord_UpdatePresence(discordRichPresence);
      new Thread(() -> {
         while (this.running) {
            try {
               this.applyPresence();
               IClientAction_GmJQLvIQ.INSTANCE.Discord_UpdatePresence(discordRichPresence);
               Thread.sleep(2000L);
            } catch (InterruptedException var2) {
               Thread.currentThread().interrupt();
               return;
            }
         }
      }, "Discord-RPC-Updater").start();
      this.discordDaemonThread.start();
   }

   private void applyPresence() {
      String text = "Singleplayer";
      if (mc != null && mc.getCurrentServerEntry() != null) {
         text = mc.getCurrentServerEntry()
            .address;
      }

      discordRichPresence.details = "Играет на: "
         + text;
      discordRichPresence.state = "User | Build: Recode";
      discordRichPresence.largeImageKey = "logo";
      discordRichPresence.largeImageText = "Vortexum";
      discordRichPresence.button_label_2 = "Телеграмм";
      discordRichPresence.button_url_2 = "https://t.me/vortexumbeta";
   }

   public DiscordManager start() {
      this.init();
      return this;
   }

   public void stopRPC() {
      this.running = false;
      IClientAction_GmJQLvIQ.INSTANCE.Discord_Shutdown();
      if (this.discordDaemonThread != null) {
         this.discordDaemonThread.interrupt();
      }
   }

   @Generated
   public RunHelper getDiscordDaemonThread() {
      return this.discordDaemonThread;
   }

   @Generated
   public boolean isRunning() {
      return this.running;
   }
}
