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


public class TypeHelper_1 {
   public final ClientOption_GGRRGytk type;
   public final int slot;

   public TypeHelper_1(ClientOption_GGRRGytk type, int slot) {
      this.type = type;
      this.slot = slot;
   }

   public ClientOption_GGRRGytk type() {
      return this.type;
   }

   public int slot() {
      return this.slot;
   }
}
