package dev.vortexum.modules.render;


import dev.vortexum.core.Module;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;

import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventUpdate;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class FullBright extends Module {
   public static FullBright INSTANCE = new FullBright();

   public FullBright() {
      super(
         "FullBright",
         "Всегда светло",
         Category.RENDER
      );
   }

   @EventLink
   public void onUpdate(
      EventUpdate val
   ) {
      if (mc.player != null && mc.world != null) {
         mc.player
            .addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 777, 1));
      }
   }

   @Override
   public void onDisable() {
      if (mc.player != null && mc.world != null) {
         mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
         super.onDisable();
      }
   }
}
