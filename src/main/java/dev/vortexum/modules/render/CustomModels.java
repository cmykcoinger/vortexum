package dev.vortexum.modules.render;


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


public class CustomModels extends Module {
   public static CustomModels INSTANCE = new CustomModels();

   public CustomModels() {
      super("CustomModels", Category.RENDER);
      String var1 = "CustomModels";
   }

   public float getHeadScale() {
      return this.isEnable() ? 2.8F : 1.0F;
   }

   public float getBodyScale() {
      return this.isEnable() ? 2.0F : 1.0F;
   }

   public float getLegsScale() {
      return this.isEnable() ? 0.35F : 1.0F;
   }

   public float getArmsScale() {
      return this.isEnable() ? 1.4F : 1.0F;
   }
}
