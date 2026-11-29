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

import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventPacket;
import dev.vortexum.api.events.implement.EventUpdate;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;

public class XCarry extends Module {
   public static XCarry INSTANCE = new XCarry();
   public BooleanSetting autoDisable = new BooleanSetting("Авто выкл", true);
   private boolean wasInInventory = false;

   public XCarry() {
      super(
         "XCarry",
         "Дополнительные слоты",
         Category.MISC
      );
      this.addSettings(new Setting[]{this.autoDisable});
   }

   @EventLink
   public void onPacket(
      EventPacket val
   ) {
      if (mc.player != null && mc.world != null) {
         if (val.getPacket() instanceof CloseHandledScreenC2SPacket
            && mc.currentScreen instanceof InventoryScreen) {
            val.cancel();
            this.wasInInventory = true;
         }
      }
   }

   @EventLink
   public void onUpdate(
      EventUpdate val2
   ) {
      if (mc.player != null && mc.world != null) {
         if (this.wasInInventory && mc.currentScreen == null) {
            if (this.autoDisable.isState()) {
               this.toggle();
            }

            this.wasInInventory = false;
         }
      }
   }
}
