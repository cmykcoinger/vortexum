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


import net.minecraft.item.Item;

public class NameHelper_2 {
   public final String name;
   public final Item item;
   public final KeybindSetting bind;

   public NameHelper_2(String name, Item item, KeybindSetting bind) {
      this.name = name;
      this.item = item;
      this.bind = bind;
   }

   public String name() {
      return this.name;
   }

   public Item item() {
      return this.item;
   }

   public KeybindSetting bind() {
      return this.bind;
   }
}
