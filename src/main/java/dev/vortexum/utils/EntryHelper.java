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

public class EntryHelper {
   public final RegistryEntry<StatusEffect> entry;
   public final int amp;
   public final int durTicks;
   public final boolean infinite;

   public EntryHelper(RegistryEntry<StatusEffect> entry, int amp, int durTicks, boolean infinite) {
      this.entry = entry;
      this.amp = amp;
      this.durTicks = durTicks;
      this.infinite = infinite;
   }

   public RegistryEntry<StatusEffect> entry() {
      return this.entry;
   }

   public int amp() {
      return this.amp;
   }

   public int durTicks() {
      return this.durTicks;
   }

   public boolean infinite() {
      return this.infinite;
   }

   public String label() {
      String name = ((StatusEffect)this.entry
            .value())
         .getName()
         .getString();
      String name2 = this.amp
            == 0
         ? ""
         : " " + roman(this.amp + 1);
      String name3 = this.infinite
         ? "inf"
         : this.durTicks
               / 20
               / 60
            + ":"
            + String.format(
               "%02d",
               this.durTicks
                  / 20
                  % 60
            );
      return name
         + name2
         + "  "
         + name3;
   }

   private static String roman(
      int n
   ) {
      return switch (n) {
         case 1 -> "I";
         case 2 -> "II";
         case 3 -> "III";
         case 4 -> "IV";
         case 5 -> "V";
         default -> String.valueOf(
         n
      );
      };
   }

}
