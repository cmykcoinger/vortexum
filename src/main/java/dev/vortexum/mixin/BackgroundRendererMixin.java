package dev.vortexum.mixin;

import dev.vortexum.modules.render.WorldTweaks;
import dev.vortexum.modules.render.SkyColor;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.world.ClientWorld;
import dev.vortexum.modules.render.NoRender;
import dev.vortexum.core.ModuleManager;
import dev.vortexum.render.ColorUtil;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Fog;
import net.minecraft.client.render.FogShape;
import net.minecraft.client.render.BackgroundRenderer.FogType;
import net.minecraft.entity.Entity;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({BackgroundRenderer.class})
public class BackgroundRendererMixin {
   @Inject(
      method = {"getFogModifier"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void Vortexum$getFogModifier(Entity entity, float tickDelta, CallbackInfoReturnable<Object> cir) {
      if (ModuleManager.INSTANCE != null) {
         NoRender noRender = ModuleManager.noRender;
         if (noRender != null && noRender.isEnabled("Плохие эффекты")) {
            cir.setReturnValue(null);
         }
      }
   }

   @Inject(
      method = {"applyFog"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void Vortexum$applyFog(
      Camera camera, FogType fogType, Vector4f color, float viewDistance, boolean thickenFog, float tickDelta, CallbackInfoReturnable<Fog> cir
   ) {
      if (ModuleManager.INSTANCE != null) {
         WorldTweaks tweaks = ModuleManager.worldTweaks;
         if (tweaks != null && tweaks.isFogEnabled()) {
            float fogDistance = Math.max(12.0F, tweaks.getFogDistance());
            float fogEnd = Math.min(viewDistance, fogDistance);
            float fogStart = Math.max(0.0F, fogEnd * 0.05F);
            int color1 = tweaks.getFogColor();
            cir.setReturnValue(new Fog(fogStart, fogEnd, FogShape.SPHERE, ColorUtil.redf(color1), ColorUtil.greenf(color1), ColorUtil.bluef(color1), 1.0F));
         }
      }
   }

   @Inject(
      method = {"getFogColor"},
      at = {@At("RETURN")}
   )
   private static void Vortexum$skyFogColor(
      Camera camera, float tickDelta, ClientWorld world, int viewDistance, float skyDarkness, CallbackInfoReturnable<Vector4f> cir
   ) {
      SkyColor sky = SkyColor.INSTANCE;
      if (sky != null && sky.isFog() && camera.getSubmersionType() == CameraSubmersionType.NONE) {
         Vector4f color = cir.getReturnValue();
         int vanilla = 0xFF000000
            | Math.min(255, (int)(color.x * 255.0F)) << 16
            | Math.min(255, (int)(color.y * 255.0F)) << 8
            | Math.min(255, (int)(color.z * 255.0F));
         int tinted = sky.recolor(vanilla, 30);
         color.set((float)(tinted >> 16 & 0xFF) / 255.0F, (float)(tinted >> 8 & 0xFF) / 255.0F, (float)(tinted & 0xFF) / 255.0F, color.w);
      }
   }
}
