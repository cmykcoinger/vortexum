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

public class LastspawntimeHolder {
   public long lastSpawnTime;
   public boolean isFriend = false;
   public boolean ownerResolved = false;
   public final List<PosHolder> points = new ArrayList<>();

   public LastspawntimeHolder() {
   }
}
