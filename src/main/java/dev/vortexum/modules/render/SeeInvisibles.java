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
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;

public class SeeInvisibles extends Module {
   public static final float INVISIBLE_ALPHA = 0.7F;
   public static final int INVISIBLE_COLOR = Math.round(178.5F) << 24 | 16777215;
   public static SeeInvisibles INSTANCE = new SeeInvisibles();

   public SeeInvisibles() {
      super("SeeInvisibles", Category.RENDER);
      String var1 = "SeeInvisibles";
   }

   @EventLink
   public void onUpdate(
      EventUpdate val2
   ) {
      if (mc.player != null && mc.world != null) {
         for (PlayerEntity player2 : mc.world
            .getPlayers()) {
            if (this.shouldRenderInvisible(
               player2
            )) {
               player2.setInvisible(
                  false
               );
            }
         }
      }
   }

   public boolean shouldRenderInvisible(
      PlayerEntity val
   ) {
      return this.isEnable()
         && mc.player != null
         && val
            != null
         && val
            != mc.player
         && (
            val.isInvisible()
               || val.hasStatusEffect(
                  StatusEffects.INVISIBILITY
               )
         );
   }
}
