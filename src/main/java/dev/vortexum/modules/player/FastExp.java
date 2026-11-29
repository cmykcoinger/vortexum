package dev.vortexum.modules.player;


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
import dev.vortexum.mixin.IMinecraftClientAccessor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class FastExp extends Module {
   public static FastExp INSTANCE = new FastExp();

   public FastExp() {
      super(
         "FastExp",
         "Позволяет бросать пузырьки опыта без задержки",
         Category.PLAYER
      );
   }

   @EventLink
   public void onUpdate(
      EventUpdate val
   ) {
      if (mc.player != null) {
         ItemStack stack = mc.player
            .getMainHandStack();
         if (stack.isOf(
            Items.EXPERIENCE_BOTTLE
         )) {
            ((IMinecraftClientAccessor)mc).setItemUseCooldown(0);
         }
      }
   }
}
