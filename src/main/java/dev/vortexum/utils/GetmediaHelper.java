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


public class GetmediaHelper implements IClientAction_QB5XzjiV {
   private final GettitleHelper media;
   private final String owner;
   private final int index;
   public static int cycle = -1;

   public GetmediaHelper(
      GettitleHelper val,
      String str,
      int n
   ) {
      this.media = val;
      this.owner = str;
      this.index = n;
   }

   @Override
   public GettitleHelper getMedia() {
      return this.media;
   }

   @Override
   public String getOwner() {
      return this.owner;
   }

   @Override
   public native void play();

   @Override
   public native void pause();

   @Override
   public native void playPause();

   @Override
   public native void stop();

   @Override
   public native void next();

   @Override
   public native void previous();

   @Override
   public native void swapCycle();

   @Override
   public native int getCycleType();

   public static int getCycle() {
      return cycle;
   }

   public static void setCycle(
      int n
   ) {
      cycle = n;
   }
}
