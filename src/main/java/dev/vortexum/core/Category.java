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


import lombok.Generated;

public enum Category {
   THEMES("Темы", "i"),
   COMBAT("Combat", "a"),
   MOVEMENT("Movement", "b"),
   RENDER("Render", "c"),
   PLAYER("Player", "d"),
   MISC("Misc", "e");

   private final String name;
   private final String icons;

   public boolean isThemesPanel() {
      return this == THEMES;
   }

   @Generated
   private Category(String var3, String var4) {
      this.name = var3;
      this.icons = var4;
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public String getIcons() {
      return this.icons;
   }
}
