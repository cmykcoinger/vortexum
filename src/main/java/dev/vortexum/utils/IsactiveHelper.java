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


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;

public final class IsactiveHelper {
   private static volatile boolean active = false;
   private static final List<StatusEffectInstance> EFFECTS = new CopyOnWriteArrayList<>();

   private IsactiveHelper() {
   }

   public static boolean isActive() {
      return active;
   }

   public static void setActive(
      boolean flag
   ) {
      active = flag;
      if (!flag
         )
       {
         EFFECTS.clear();
      }
   }

   public static List<StatusEffectInstance> getEffects() {
      return Collections.unmodifiableList(EFFECTS);
   }

   public static void addEffect(
      RegistryEntry<StatusEffect> effect,
      int n,
      int n2,
      boolean flag
   ) {
      if (effect
         != null) {
         removeEffect(
            effect
         );
         int x = flag
            ? -1
            : Math.max(
               1,
               n2
            );
         EFFECTS.add(
            new StatusEffectInstance(
               effect,
               x,
               Math.max(
                  0,
                  n
               )
            )
         );
      }
   }

   public static void removeEffect(
      RegistryEntry<StatusEffect> effect
   ) {
      if (effect
         != null) {
         EFFECTS.removeIf(
            val -> val.getEffectType()
                     .value()
                  == effect.value()
         );
      }
   }

   public static void clearEffects() {
      EFFECTS.clear();
   }

   public static void tick() {
      if (active) {
         List val = new ArrayList<>(
            EFFECTS.size()
         );
         boolean flag = false;

         for (StatusEffectInstance effect : EFFECTS) {
            if (effect.isInfinite()
               )
             {
               val.add(
                  effect
               );
            } else {
               int i = effect.getDuration()
                  - 1;
               if (i
                  <= 0) {
                  flag = true;
               } else {
                  val.add(
                     new StatusEffectInstance(
                        effect.getEffectType(),
                        i,
                        effect.getAmplifier()
                     )
                  );
                  flag = true;
               }
            }
         }

         if (flag
            )
          {
            EFFECTS.clear();
            EFFECTS.addAll(
               val
            );
         }
      }
   }
}
