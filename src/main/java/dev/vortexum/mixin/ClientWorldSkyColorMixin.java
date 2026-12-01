package dev.vortexum.mixin;

import dev.vortexum.modules.render.SkyColor;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ClientWorld.class})
public class ClientWorldSkyColorMixin {
   @Inject(method = {"getSkyColor"}, at = {@At("RETURN")}, cancellable = true)
   private void vortexum$skyColor(Vec3d cameraPos, float tickDelta, CallbackInfoReturnable<Integer> cir) {
      SkyColor sky = SkyColor.INSTANCE;
      if (sky != null && sky.isEnable()) {
         cir.setReturnValue(sky.recolor(cir.getReturnValue(), 0));
      }
   }

   @Inject(method = {"getCloudsColor"}, at = {@At("RETURN")}, cancellable = true)
   private void vortexum$cloudsColor(float tickDelta, CallbackInfoReturnable<Integer> cir) {
      SkyColor sky = SkyColor.INSTANCE;
      if (sky != null && sky.isClouds()) {
         int vanilla = cir.getReturnValue();
         int tinted = sky.recolor(vanilla, 60);
         int r = ((vanilla >> 16 & 0xFF) + (tinted >> 16 & 0xFF) * 2) / 3;
         int g = ((vanilla >> 8 & 0xFF) + (tinted >> 8 & 0xFF) * 2) / 3;
         int b = ((vanilla & 0xFF) + (tinted & 0xFF) * 2) / 3;
         cir.setReturnValue(vanilla & 0xFF000000 | r << 16 | g << 8 | b);
      }
   }
}
