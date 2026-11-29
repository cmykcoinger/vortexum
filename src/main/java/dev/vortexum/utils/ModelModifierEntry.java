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


import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.registry.entry.RegistryEntry;

public class ModelModifierEntry {
   public final RegistryEntry<EntityAttribute> attribute;
   public final Operation operation;
   public final double value;

   public ModelModifierEntry(RegistryEntry<EntityAttribute> attribute, Operation operation, double value) {
      this.attribute = attribute;
      this.operation = operation;
      this.value = value;
   }

   public RegistryEntry<EntityAttribute> attribute() {
      return this.attribute;
   }

   public Operation operation() {
      return this.operation;
   }

   public double value() {
      return this.value;
   }

   @Override
   public boolean equals(
      Object val
   ) {
      if (this
         == val
         )
       {
         return true;
      } else {
         return !(
               val instanceof ModelModifierEntry val2
            )
            ? false
            : this.attribute
                  .equals(
                     val2.attribute
                  )
               && this.operation
                  == val2.operation
               && Math.abs(
                     this.value
                        - val2.value
                  )
                  < 1.0E-6;
      }
   }

   @Override
   public int hashCode() {
      long time = Math.round(
         this.value * 1000000.0
      );
      int n = this.attribute
         .hashCode();
      n = 31
            * n
         + this.operation.hashCode();
      return 31
            * n
         + Long.hashCode(
            time
         );
   }

}
