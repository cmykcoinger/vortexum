package dev.vortexum.core;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.Generated;

public class ManagerBase<T> {
   private final ObjectArrayList<T> object = new ObjectArrayList();

   @Generated
   public ObjectArrayList<T> getObject() {
      return this.object;
   }
}
