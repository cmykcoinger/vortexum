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


public class AutoBuy extends Module {
   public static AutoBuy INSTANCE = new AutoBuy();
   public KeybindSetting openKey;

   public AutoBuy() {
      super("AutoBuy", Category.MISC);
      this.openKey = new KeybindSetting(
         "Бинд гуи",
         -1
      );
      this.addSettings(new Setting[]{this.openKey});
      this.setHidden(true);
   }
}
