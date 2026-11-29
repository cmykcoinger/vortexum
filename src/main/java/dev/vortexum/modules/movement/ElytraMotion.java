package dev.vortexum.modules.movement;



import dev.vortexum.modules.combat.Aura;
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

import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventMove;
import net.minecraft.util.math.Vec3d;

public class ElytraMotion extends Module {
   public static ElytraMotion INSTANCE = new ElytraMotion();
   public NumberSetting distance = new NumberSetting("Дистанция до игрока", 3.0F, 0.0F, 6.0F, 0.1F);
   public BooleanSetting bypass = new BooleanSetting("Обход", false);

   public ElytraMotion() {
      super("ElytraMotion", "Зависает рядом с игроком на эликах", Category.MOVEMENT);
      this.addSettings(new Setting[]{
         this.distance,
         this.bypass
      });
   }

   @EventLink
   public void onMove(
      EventMove val
   ) {
      if (this.isEnable()) {
         Aura val2 = ModuleManager.aura;
         if (mc.player != null
            && mc.world != null
            && val2.getTarget()
               != null) {
            if (mc.player.isGliding()
               && mc.player
                     .distanceTo(
                        val2.getTarget()
                     )
                  < this.distance.getValue().floatValue()) {
               if (this.bypass.isState()) {
                  float y = mc.player
                     .getYaw();
                  double d = Math.toRadians(
                     (double)y
                  );
                  double d2 = 0.01;
                  double d3 = -1.0E-4;
                  double d4 = -Math.sin(
                        d
                     )
                     * d2;
                  double d5 = Math.cos(
                        d
                     )
                     * d2;
                  val.setMovePos(
                     new Vec3d(
                        d4,
                        d3,
                        d5
                     )
                  );
               } else {
                  val.setMovePos(
                     Vec3d.ZERO
                  );
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
   }
}
