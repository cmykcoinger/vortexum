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


public class BuildHelper {
   private final NativeDisconnectedJoinrequestStruct handlers = new NativeDisconnectedJoinrequestStruct();

   public NativeDisconnectedJoinrequestStruct build() {
      return this.handlers;
   }

   public BuildHelper disconnected(
      IClientAction_DynyaooE val
   ) {
      this.handlers.disconnected = val;
      return this;
   }

   public BuildHelper errored(
      IClientAction_BBV7RNmy val
   ) {
      this.handlers.errored = val;
      return this;
   }

   public BuildHelper ready(
      IClientAction_FvBRX2pb val
   ) {
      this.handlers.ready = val;
      return this;
   }

   public BuildHelper joinRequest(
      IClientAction_Wu2s8fhS val
   ) {
      this.handlers.joinRequest = val;
      return this;
   }

   public BuildHelper joinGame(
      IClientAction_VT005wLb val
   ) {
      this.handlers.joinGame = val;
      return this;
   }

   public BuildHelper spectateGame(
      IClientAction_RCeGZEVl val
   ) {
      this.handlers.spectateGame = val;
      return this;
   }
}
