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


public class TypeHelper {
   public final ClientOption_DDpev0RQ type;
   public final int sourceSlot;
   public final int hotbarSlot;

   public TypeHelper(ClientOption_DDpev0RQ type, int sourceSlot, int hotbarSlot) {
      this.type = type;
      this.sourceSlot = sourceSlot;
      this.hotbarSlot = hotbarSlot;
   }

   public ClientOption_DDpev0RQ type() {
      return this.type;
   }

   public int sourceSlot() {
      return this.sourceSlot;
   }

   public int hotbarSlot() {
      return this.hotbarSlot;
   }
}
