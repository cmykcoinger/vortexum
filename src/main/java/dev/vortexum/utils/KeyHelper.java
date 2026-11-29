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


public class KeyHelper {
   public final String key;
   public final String text;
   public final int col;
   public final boolean isstaff;

   public KeyHelper(String key, String text, int col, boolean isstaff) {
      this.key = key;
      this.text = text;
      this.col = col;
      this.isstaff = isstaff;
   }

   public String key() {
      return this.key;
   }

   public String text() {
      return this.text;
   }

   public int col() {
      return this.col;
   }

   public boolean isstaff() {
      return this.isstaff;
   }
}
