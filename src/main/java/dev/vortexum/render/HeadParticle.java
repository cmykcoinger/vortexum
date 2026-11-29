package dev.vortexum.render;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;

public class HeadParticle extends BaseCustomParticle {
   public HeadParticle(
      ClientWorld val,
      double d,
      double d2,
      double d3,
      SpriteProvider val2,
      double d4,
      double d5,
      double d6
   ) {
      super(
         val,
         d,
         d2,
         d3,
         val2,
         d4,
         d5,
         d6
      );
      this.setColor(1.0F, 1.0F, 1.0F);
      this.setAlpha(0.85F);
   }
}
