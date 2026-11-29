package dev.vortexum.mixin;

import dev.vortexum.utils.IClientAction_PPRmC3gr;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({LivingEntityRenderState.class})
public class LivingEntityRenderStateMixin implements IClientAction_PPRmC3gr {
   @Unique
   private boolean Vortexum$seeInvisiblesTarget;

   @Override
   public boolean Vortexum$isSeeInvisiblesTarget() {
      return this.Vortexum$seeInvisiblesTarget;
   }

   @Override
   public void Vortexum$setSeeInvisiblesTarget(boolean value) {
      this.Vortexum$seeInvisiblesTarget = value;
   }
}
