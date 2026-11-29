package dev.vortexum.modules.misc;


import dev.vortexum.core.Module;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;

import lombok.Generated;

public class NoPush extends Module {
   public static NoPush INSTANCE = new NoPush();
   private MultiBooleanSetting collisionList;

   public NoPush() {
      super(
         "NoPush",
         "Отключает коллизию",
         Category.MISC
      );
      this.collisionList = new MultiBooleanSetting("Коллизия", new BooleanSetting[]{
         new BooleanSetting("Блоки", true),
         new BooleanSetting("Вода", false),
         new BooleanSetting(
         "Удочик", true
      ),
         new BooleanSetting(
         "Игроки", true
      )
      });
      this.addSettings(new Setting[]{this.collisionList});
   }

   @Generated
   public MultiBooleanSetting getCollisionList() {
      return this.collisionList;
   }

   @Generated
   public void setCollisionList(
      MultiBooleanSetting val
   ) {
      this.collisionList = val;
   }
}
