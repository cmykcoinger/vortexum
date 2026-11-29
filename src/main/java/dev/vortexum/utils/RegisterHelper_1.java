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


import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class RegisterHelper_1 {
   public static final SimpleParticleType WATER_SPLASH_EMITTER = FabricParticleTypes.simple(true);
   public static final SimpleParticleType WATER_SPLASH = FabricParticleTypes.simple(true);
   public static final SimpleParticleType WATER_SPLASH_FOAM = FabricParticleTypes.simple(true);
   public static final SimpleParticleType WATER_SPLASH_RING = FabricParticleTypes.simple(true);

   private RegisterHelper_1() {
   }

   public static void register() {
      Registry var10000 = Registries.PARTICLE_TYPE;
      String var3 = "elysium";
      Registry.register(var10000, Identifier.of(var3, "water_splash_emitter"), WATER_SPLASH_EMITTER);
      var10000 = Registries.PARTICLE_TYPE;
      String var5 = "elysium";
      Registry.register(var10000, Identifier.of(var5, "water_splash"), WATER_SPLASH);
      var10000 = Registries.PARTICLE_TYPE;
      String var7 = "elysium";
      Registry.register(var10000, Identifier.of(var7, "water_splash_foam"), WATER_SPLASH_FOAM);
      var10000 = Registries.PARTICLE_TYPE;
      String var9 = "elysium";
      Registry.register(var10000, Identifier.of(var9, "water_splash_ring"), WATER_SPLASH_RING);
   }
}
