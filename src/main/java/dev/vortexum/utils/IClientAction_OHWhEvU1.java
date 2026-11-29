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


import com.sun.jna.Library;
import com.sun.jna.Platform;

public interface IClientAction_OHWhEvU1 extends Library {
   public IClientAction_OHWhEvU1 INSTANCE = !Platform.isWindows() && !Platform.isLinux() ? null : EncryptHelper.loadNativeLib();
}
