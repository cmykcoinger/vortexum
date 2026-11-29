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


public class PlayernameHelper {
   public final String playerName;
   public final int percent;
   public final double distance;

   public PlayernameHelper(String playerName, int percent, double distance) {
      this.playerName = playerName;
      this.percent = percent;
      this.distance = distance;
   }

   public String playerName() {
      return this.playerName;
   }

   public int percent() {
      return this.percent;
   }

   public double distance() {
      return this.distance;
   }
}
