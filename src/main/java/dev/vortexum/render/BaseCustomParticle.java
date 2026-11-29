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


import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;

public class BaseCustomParticle extends SpriteBillboardParticle {
   private final SpriteProvider sprites;
   private final float startScale;

   public BaseCustomParticle(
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
         d4,
         d5,
         d6
      );
      this.sprites = val2;
      this.startScale = 0.08F + this.random.nextFloat() * 0.05F;
      this.maxAge = 18
         + this.random.nextInt(8);
      this.collidesWithWorld = false;
      this.scale = this.startScale;
      this.setColor(0.86F, 0.94F, 1.0F);
      this.setAlpha(0.95F);
      this.setSpriteForAge(
         val2
      );
   }

   public void tick() {
      if (this.age++ >= this.maxAge) {
         this.markDead();
      } else {
         this.velocityY -= 0.02;
         this.velocityX *= 0.92;
         this.velocityY *= 0.88;
         this.velocityZ *= 0.92;
         this.move(this.velocityX, this.velocityY, this.velocityZ);
         float alpha = (float)this.age
            / (float)this.maxAge;
         this.scale = this.startScale
            * (
               0.9F
                  + alpha
                     * 0.7F
            );
         this.setAlpha(
            MathHelper.clamp(
               1.0F
                  - alpha,
               0.0F,
               1.0F
            )
         );
         this.setSpriteForAge(this.sprites);
      }
   }

   public ParticleTextureSheet getType() {
      return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
   }
}
