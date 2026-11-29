package dev.vortexum.settings;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


import dev.vortexum.Vortexum;
import java.awt.Color;
import java.util.function.Supplier;
import lombok.Generated;

public abstract class Setting implements IMinecraft {
   private final String name;
   public Supplier<Boolean> visible = () -> true;
   public Color color = Color.WHITE;

   public Setting(
      String str
   ) {
      this.name = str;
   }

   public Boolean visible() {
      return this.visible.get();
   }

   public String displayName() {
      return Vortexum.INSTANCE.localizationStorage == null ? this.name : Vortexum.INSTANCE.localizationStorage.translate(this.name);
   }

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public Color color() {
      return this.color;
   }
}
