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


import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

public class NativeDisconnectedJoinrequestStruct extends Structure {
   public IClientAction_DynyaooE disconnected;
   public IClientAction_Wu2s8fhS joinRequest;
   public IClientAction_RCeGZEVl spectateGame;
   public IClientAction_FvBRX2pb ready;
   public IClientAction_BBV7RNmy errored;
   public IClientAction_VT005wLb joinGame;

   protected List<String> getFieldOrder() {
      return Arrays.asList(new String[]{"ready", "disconnected", "errored", "joinGame", "spectateGame", "joinRequest"});
   }
}
