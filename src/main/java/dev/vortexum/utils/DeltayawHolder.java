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


public class DeltayawHolder {
   public float deltaYaw;
   public float deltaPitch;
   public float signedYaw;
   public float signedPitch;
   public float rotationSpeed;
   public float jitterScore;
   public float jitterYawSpeed;
   public float jitterPitchSpeed;
   public long timeDeltaMs;
   public boolean isJittering;
   public boolean attacking;
   public boolean combatFrame;
   public boolean instantSnap;

   public DeltayawHolder() {
   }

   public boolean isCombatLike() {
      return this.attacking || this.combatFrame || this.instantSnap;
   }
}
