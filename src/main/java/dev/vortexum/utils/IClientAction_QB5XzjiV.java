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


public interface IClientAction_QB5XzjiV {
   public String getOwner();

   public GettitleHelper getMedia();

   public void play();

   public void pause();

   public void playPause();

   public void stop();

   public void next();

   public void previous();

   public void swapCycle();

   public int getCycleType();
}
