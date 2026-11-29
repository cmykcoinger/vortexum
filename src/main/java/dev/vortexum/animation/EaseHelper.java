package dev.vortexum.animation;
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
import dev.vortexum.utils.*;


public class EaseHelper extends OvershootEasing {
   public EaseHelper() {
   }

   public EaseHelper(
      float f
   ) {
      super(
         f
      );
   }

   @Override
   public float ease(
      float f,
      float f2,
      float f3,
      float f4
   ) {
      float f5 = this.getOvershoot();
      float var6;
      return f3
            * (
               (
                        var6 = f
                              / f4
                           - 1.0F
                     )
                     * var6
                     * (
                        (
                                 f5
                                    + 1.0F
                              )
                              * var6
                           + f5
                     )
                  + 1.0F
            )
         + f2;
   }
}
