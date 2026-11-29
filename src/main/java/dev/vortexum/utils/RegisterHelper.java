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

public final class RegisterHelper {
   public static final SimpleParticleType REVIVE = FabricParticleTypes.simple(true);
   public static final SimpleParticleType REVIVE_SPARK = FabricParticleTypes.simple(true);

   private RegisterHelper() {
   }

   public static void register() {
      Registry.register(
         Registries.PARTICLE_TYPE, Identifier.of("elysium", "revive"), REVIVE
      );
      Registry.register(
         Registries.PARTICLE_TYPE, Identifier.of("elysium", "revive_spark"), REVIVE_SPARK
      );
   }
}
