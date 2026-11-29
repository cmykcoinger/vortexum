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


import lombok.Generated;
import net.minecraft.network.packet.Packet;

public class GetsendtimeHelper {
   public final Packet<?> packet;
   public final long sendTime;

   public GetsendtimeHelper(
      Packet<?> val,
      long time
   ) {
      this.packet = val;
      this.sendTime = time;
   }

   @Generated
   public Packet<?> getPacket() {
      return this.packet;
   }

   @Generated
   public long getSendTime() {
      return this.sendTime;
   }
}
