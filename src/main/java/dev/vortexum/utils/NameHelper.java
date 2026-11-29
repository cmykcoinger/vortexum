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


import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.session.Session;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.ClientConnection;

public final class NameHelper {
   private final String name;
   private final String address;
   private final ClientConnection connection;
   private final ClientPlayNetworkHandler handler;
   private final ClientWorld world;
   private final ClientPlayerEntity player;
   private final ClientPlayerInteractionManager interactionManager;
   private final Session session;
   private final ServerInfo serverInfo;

   public NameHelper(
      String str,
      String str2,
      ClientConnection val,
      ClientPlayNetworkHandler hand,
      ClientWorld val2,
      ClientPlayerEntity player2,
      ClientPlayerInteractionManager player3,
      Session val3,
      ServerInfo val4
   ) {
      this.name = str;
      this.address = str2;
      this.connection = val;
      this.handler = hand;
      this.world = val2;
      this.player = player2;
      this.interactionManager = player3;
      this.session = val3;
      this.serverInfo = val4;
   }

   public String name() {
      return this.name;
   }

   public String address() {
      return this.address;
   }

   public ClientConnection connection() {
      return this.connection;
   }

   public ClientPlayNetworkHandler handler() {
      return this.handler;
   }

   public ClientWorld world() {
      return this.world;
   }

   public ClientPlayerEntity player() {
      return this.player;
   }

   public ClientPlayerInteractionManager interactionManager() {
      return this.interactionManager;
   }

   public Session session() {
      return this.session;
   }

   public ServerInfo serverInfo() {
      return this.serverInfo;
   }
}
