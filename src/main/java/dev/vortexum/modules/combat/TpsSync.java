package dev.vortexum.modules.combat;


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

import dev.vortexum.Vortexum;
import net.minecraft.util.math.MathHelper;

public class TpsSync extends Module {
   public static TpsSync INSTANCE = new TpsSync();

   public TpsSync() {
      super(
         "TpsSync",
         "Синхронизация с TPS сервера",
         Category.COMBAT
      );
   }

   public float getCurrentTPS() {
      if (Vortexum.INSTANCE != null && Vortexum.INSTANCE.tpsCalc != null) {
         float f = Vortexum.INSTANCE
            .tpsCalc
            .getTPS();
         return MathHelper.clamp(
            f,
            0.1F,
            20.0F
         );
      } else {
         return 20.0F;
      }
   }

   public long getAdjustedCooldown(
      long val
   ) {
      if (!this.isEnable()) {
         return val;
      } else {
         float f = this.getCurrentTPS();
         if (f
            >= 20.0F) {
            return val;
         } else {
            float f2 = 20.0F
               / f;
            float f3 = 1.0F
               + (
                     20.0F
                        - f
                  )
                  * 0.05F;
            long val2 = (long)(
               (float)val
                  * f2
                  * f3
            );
            return Math.min(
               val2,
               3000L
            );
         }
      }
   }

   public boolean canAttack(
      long val,
      long val2,
      long val3
   ) {
      if (!this.isEnable()) {
         return val3
            >= val
               + val2;
      } else {
         long val4 = this.getAdjustedCooldown(
            val2
         );
         return val3
            >= val
               + val4;
      }
   }
}
