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


public enum WardenBotState {
   IDLE,
   PATH,
   WAIT_GUI,
   LOOT,
   GO_HOME,
   WAIT_HOME_LOAD,
   HOME_PATH,
   WAIT_HOME_GUI,
   DUMP,
   GO_WARP,
   WAIT_WARP_LOAD;
}
