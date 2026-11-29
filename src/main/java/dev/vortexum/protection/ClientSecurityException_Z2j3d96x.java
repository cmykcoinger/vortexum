package dev.vortexum.protection;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;



public class ClientSecurityException_Z2j3d96x extends RuntimeException {
   public ClientSecurityException_Z2j3d96x() {
      super(CryptoUtil.generateSecureToken(32));
   }
}
