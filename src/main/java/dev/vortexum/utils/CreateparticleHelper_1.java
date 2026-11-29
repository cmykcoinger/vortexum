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



import dev.vortexum.modules.render.*;
import net.fabricmc.fabric.api.client.particle.v1.FabricSpriteProvider;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;

public final class CreateparticleHelper_1 implements ParticleFactory<SimpleParticleType> {
   private final FabricSpriteProvider sprites;

   public CreateparticleHelper_1(
      FabricSpriteProvider val
   ) {
      this.sprites = val;
   }

   public Particle createParticle(
      SimpleParticleType val,
      ClientWorld val2,
      double d,
      double d2,
      double d3,
      double d4,
      double d5,
      double d6
   ) {
      return new CustomTrailParticle_DJSJBcgb(
         val2,
         d,
         d2,
         d3,
         this.sprites,
         d4,
         d5,
         d6
      );
   }
}
