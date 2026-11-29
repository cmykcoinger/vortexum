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


public class LowernameHelper {
   public final String lowerName;
   public final float width;
   public final float anim;

   public LowernameHelper(String lowerName, float width, float anim) {
      this.lowerName = lowerName;
      this.width = width;
      this.anim = anim;
   }

   public String lowerName() {
      return this.lowerName;
   }

   public float width() {
      return this.width;
   }

   public float anim() {
      return this.anim;
   }
}
