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
import java.util.List;
import net.minecraft.util.Identifier;

public class CustomItemModel {
   public final Identifier prettyModel;
   public final Identifier simpleModel;
   public final List<ModelModifierEntry> attributes;

   public CustomItemModel(Identifier prettyModel, Identifier simpleModel, List<ModelModifierEntry> attributes) {
      this.prettyModel = prettyModel;
      this.simpleModel = simpleModel;
      this.attributes = attributes;
   }

   public Identifier prettyModel() {
      return this.prettyModel;
   }

   public Identifier simpleModel() {
      return this.simpleModel;
   }

   public List<ModelModifierEntry> attributes() {
      return this.attributes;
   }

   public Identifier getModel(
      boolean flag
   ) {
      return flag
         ? this.simpleModel
         : this.prettyModel;
   }

   public boolean matches(
      List<ModelModifierEntry> list
   ) {
      if (this.attributes.size()
         != list.size()
         )
       {
         return false;
      } else {
         List val = new ArrayList<>(
            list
         );

         for (ModelModifierEntry val2 : this.attributes) {
            int i = val.indexOf(
               val2
            );
            if (i
               < 0) {
               return false;
            }

            val.remove(
               i
            );
         }

         return val.isEmpty();
      }
   }

}
