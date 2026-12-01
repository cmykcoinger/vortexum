package dev.vortexum.mixin;

import dev.vortexum.modules.render.NoRender;
import dev.vortexum.modules.render.AspectRatio;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.vortexum.core.ModuleManager;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GameRenderer.class})
public class GameRendererMixin {
   @Inject(
      method = {"tiltViewWhenHurt"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void Vortexum$noHurtCameraShake(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
      if (ModuleManager.INSTANCE != null) {
         NoRender noRender = ModuleManager.noRender;
         if (noRender != null && noRender.isEnabled("Тряска")) {
            ci.cancel();
         }
      }
   }

   @Inject(
      method = {"showFloatingItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void Vortexum$hideTotemAnimation(ItemStack stack, CallbackInfo ci) {
      if (ModuleManager.INSTANCE != null && stack != null && stack.isOf(Items.TOTEM_OF_UNDYING)) {
         NoRender noRender = ModuleManager.noRender;
         if (noRender != null && noRender.isTotemAnimationDisabled()) {
            ci.cancel();
         }
      }
   }

   @Inject(
      method = {"getBasicProjectionMatrix"},
      at = {@At("RETURN")}
   )
   private void Vortexum$aspectRatio(float fovDegrees, CallbackInfoReturnable<Matrix4f> cir) {
      AspectRatio aspect = AspectRatio.INSTANCE;
      if (aspect != null && aspect.isEnable()) {
         Window window = MinecraftClient.getInstance().getWindow();
         if (window.getFramebufferHeight() > 0) {
            float windowRatio = (float)window.getFramebufferWidth() / (float)window.getFramebufferHeight();
            cir.getReturnValue().scaleLocal(windowRatio / Math.max(0.1F, aspect.getRatio()), 1.0F, 1.0F);
         }
      }
   }
}
