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


public class EaseHelper_2 extends OvershootEasing {
   public EaseHelper_2() {
   }

   public EaseHelper_2(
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
      float var7;
      float var8;
      float var9;
      return (
               var6 = f
                  / (
                     f4
                        / 2.0F
                  )
            )
            < 1.0F
         ? f3
               / 2.0F
               * var6
               * var6
               * (
                  (
                           (
                                 var8 = f5
                                    * 1.525F
                              )
                              + 1.0F
                        )
                        * var6
                     - var8
               )
            + f2
         : f3
               / 2.0F
               * (
                  (var7 = var6 - 2.0F)
                        * var7
                        * (
                           (
                                    (
                                          var9 = f5
                                             * 1.525F
                                       )
                                       + 1.0F
                                 )
                                 * var7
                              + var9
                        )
                     + 2.0F
               )
            + f2;
   }
}
