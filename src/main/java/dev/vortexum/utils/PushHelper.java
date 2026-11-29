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



import dev.vortexum.modules.misc.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class PushHelper {
   public static final long DURATION_MS = 2500L;
   private static final long MODULE_SOUND_STARTUP_MUTE_MS = 4000L;
   private static final long INIT_TIME_MS = System.currentTimeMillis();
   private static final List<IscustomHelper> entries = new ArrayList<>();

   public static void push(
      String str,
      String str2,
      boolean flag
   ) {
      if (str
            != null
         && !str.isEmpty()
         )
       {
         entries.add(
            new IscustomHelper(
               str,
               str2,
               flag,
               null,
               null,
               System.currentTimeMillis()
            )
         );
         playModuleSound(
            flag
         );
      }
   }

   public static void pushCustom(
      String str,
      String str2
   ) {
      if (str
            != null
         && !str.isEmpty()
         )
       {
         entries.add(
            new IscustomHelper(
               str,
               str2,
               false,
               str,
               null,
               System.currentTimeMillis()
            )
         );
      }
   }

   public static void pushItemNotification(
      String str,
      ItemStack stack
   ) {
      if (str
            != null
         && !str.isEmpty()
         )
       {
         entries.add(
            new IscustomHelper(
               str,
               null,
               false,
               str,
               stack,
               System.currentTimeMillis()
            )
         );
      }
   }

   public static List<IscustomHelper> getActive() {
      long time = System.currentTimeMillis();
      Iterator<IscustomHelper> val = entries.iterator();

      while (
         val.hasNext()
      ) {
         IscustomHelper val2 = val.next();
         if (time
               - val2.startTime
            > 2500L) {
            val.remove();
         }
      }

      return entries;
   }

   private static void playModuleSound(
      boolean flag
   ) {
      if (System.currentTimeMillis() - INIT_TIME_MS >= 4000L) {
         ClientSounds val = ClientSounds.INSTANCE;
         if (val
               != null
            && val.isEnable()
            )
          {
            String str = val.stateSounds
               .getCurrent();
            if ("Celestial"
               .equals(
                  str
               )) {
               String str2 = flag
                  ? "celestial_enable"
                  : "celestial_disable";
               float x = 1.0F;
               float x2 = val.volume
                     .get()
                  / val.volume
                     .getMax();

               try {
                  MinecraftClient val2 = MinecraftClient.getInstance();
                  if (val2
                        != null
                     && val2.getSoundManager()
                        != null) {
                     SoundEvent event = SoundEvent.of(
                        Identifier.of(
                           "vortexum",
                           str2
                        )
                     );
                     val2.getSoundManager()
                        .play(
                           PositionedSoundInstance.master(
                              event,
                              x,
                              x2
                           )
                        );
                  }
               } catch (Exception var8) {
               }
            }
         }
      }
   }
}
