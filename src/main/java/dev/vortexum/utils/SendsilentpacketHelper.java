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


import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.network.packet.Packet;

public final class SendsilentpacketHelper implements IMinecraft {
   private static final List<Packet<?>> silentPackets = new ArrayList<>();

   public static void sendSilentPacket(
      Packet<?> val
   ) {
      silentPackets.add(
         val
      );
      mc.getNetworkHandler()
         .sendPacket(
            val
         );
   }

   public static void sendPacket(
      Packet<?> val
   ) {
      mc.getNetworkHandler()
         .sendPacket(
            val
         );
   }

   @Generated
   private SendsilentpacketHelper() {
      throw new UnsupportedOperationException(
         "This is a utility class and cannot be instantiated"
      );
   }

   @Generated
   public static List<Packet<?>> getSilentPackets() {
      return silentPackets;
   }
}
