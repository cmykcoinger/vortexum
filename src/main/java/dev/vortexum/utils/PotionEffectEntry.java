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


import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.entry.RegistryEntry;

public class PotionEffectEntry {
   public final RegistryEntry<StatusEffect> effect;
   public final int amplifier;

   public PotionEffectEntry(RegistryEntry<StatusEffect> effect, int amplifier) {
      this.effect = effect;
      this.amplifier = amplifier;
   }

   public RegistryEntry<StatusEffect> effect() {
      return this.effect;
   }

   public int amplifier() {
      return this.amplifier;
   }
}
