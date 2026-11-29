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


import net.minecraft.text.Text;

public class ScoreboardLine {
   public final Text name;
   public final Text score;
   public final int scoreWidth;

   public ScoreboardLine(
      Text text,
      Text text2,
      int n
   ) {
      this.name = text;
      this.score = text2;
      this.scoreWidth = n;
   }

   public Text name() {
      return this.name;
   }

   public Text score() {
      return this.score;
   }

   public int scoreWidth() {
      return this.scoreWidth;
   }
}
