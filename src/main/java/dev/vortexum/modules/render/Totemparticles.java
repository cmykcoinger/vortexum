package dev.vortexum.modules.render;

import dev.vortexum.core.Module;
import dev.vortexum.core.Category;
import dev.vortexum.utils.SpawnHelper;
import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventPopTotem;

public class Totemparticles extends Module {
   public static final Totemparticles INSTANCE = new Totemparticles();

   public Totemparticles() {
      super("TotemParticles", "Custom totem particles", Category.RENDER);
   }

   @EventLink
   public void onPopTotem(EventPopTotem event) {
      if (event != null && event.getPlayer() != null) {
         SpawnHelper.spawn(event.getPlayer());
      }
   }
}
