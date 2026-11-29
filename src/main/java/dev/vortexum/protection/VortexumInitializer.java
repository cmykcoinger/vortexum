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


import dev.vortexum.Vortexum;
import dev.vortexum.api.events.EventInvoker;

public class VortexumInitializer implements IMinecraft {
   public void onInitialize() {
      EventInvoker.register(this);
      this.initStorages();
   }

   public void initStorages() {
      Vortexum.INSTANCE.moduleStorage = new ModuleStorage();
      Vortexum.INSTANCE.themeStorage = new ThemeStorage();
      Vortexum.INSTANCE.tpsCalc = new TpsCalc();
      EventInvoker.register(Vortexum.INSTANCE.tpsCalc);
      Vortexum.INSTANCE.localizationStorage = new LocalizationStorage();
      Vortexum.INSTANCE.freeLookStorage = new FreeLookStorage();
      Vortexum.INSTANCE.rotationStorage = new RotationStorage();
      Vortexum.INSTANCE.serverStorage = new ServerStorage();
      Vortexum.INSTANCE.friendStorage = new FriendStorage();
      Vortexum.INSTANCE.macroStorage = new MacroStorage();
      Vortexum.INSTANCE.staffStorage = new StaffStorage();
      Vortexum.INSTANCE.waypointStorage = new WaypointStorage();
      Vortexum.INSTANCE.commandStorage = new CommandStorage();
      Vortexum.INSTANCE.configStorage = new ConfigStorage();
   }
}
