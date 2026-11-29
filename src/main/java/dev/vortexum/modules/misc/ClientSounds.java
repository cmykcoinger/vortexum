package dev.vortexum.modules.misc;


import dev.vortexum.core.Module;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


public class ClientSounds extends Module {
   public static ClientSounds INSTANCE = new ClientSounds();
   public final ModeSetting stateSounds;
   public final NumberSetting volume;

   public ClientSounds() {
      super("ClientSounds", Category.MISC);
      String var1 = "ClientSounds";
      String var3 = "Режим";
      String var5 = "Celestial";
      this.stateSounds = new ModeSetting(var3, var5, new String[]{"Celestial"});
      this.volume = new NumberSetting(
         "Громкость", 50.0F, 1.0F, 100.0F, 0.5F
      );
      this.addSettings(new Setting[]{
         this.stateSounds,
         this.volume
      });
   }
}
