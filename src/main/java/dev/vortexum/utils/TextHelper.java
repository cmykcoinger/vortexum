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


public class TextHelper {
   public final String text;
   public final int color;

   public TextHelper(String text, int color) {
      this.text = text;
      this.color = color;
   }

   public String text() {
      return this.text;
   }

   public int color() {
      return this.color;
   }
}
