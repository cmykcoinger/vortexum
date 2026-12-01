package dev.vortexum.mixin;

import dev.vortexum.modules.render.HitColor;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({OverlayTexture.class})
public class OverlayTextureMixin {
   @Shadow
   @Final
   private NativeImageBackedTexture texture;
   @Unique
   private int vortexum$appliedHurtColor = HitColor.VANILLA;
   @Unique
   private long vortexum$lastUpload;

   @Inject(method = {"setupOverlayColor"}, at = {@At("HEAD")})
   private void vortexum$applyHitColor(CallbackInfo ci) {
      HitColor hitColor = HitColor.INSTANCE;
      int wanted = hitColor == null ? HitColor.VANILLA : hitColor.getOverlayColor();
      if (wanted != this.vortexum$appliedHurtColor) {
         long now = System.currentTimeMillis();
         if (hitColor != null && hitColor.isAnimated() && now - this.vortexum$lastUpload < 50L) {
            return;
         }

         NativeImage image = this.texture.getImage();
         if (image != null) {
            for (int y = 0; y < 8; y++) {
               for (int x = 0; x < 16; x++) {
                  image.setColorArgb(x, y, wanted);
               }
            }

            this.texture.upload();
            this.vortexum$appliedHurtColor = wanted;
            this.vortexum$lastUpload = now;
         }
      }
   }
}
