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

public class StatusHolder {
   public String status;
   public List<TextHolder> segments;
   public float prefixWidth12;
   public float prefixWidth14;
   public float nameWidth12;
   public float nameWidth14;
   public StatusHolder(
      String str
   ) {
      this.status = str;
      this.segments = new ArrayList<>();
   }
}
