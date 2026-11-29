package dev.vortexum.mixin;

import dev.vortexum.Vortexum;
import dev.vortexum.hud.Draggable;
import dev.vortexum.hud.Draggables;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.Window;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ChatScreen.class})
public class ChatScreenMixin {
   @Unique
   private boolean Vortexum$leftPressed;

   @Inject(
      method = {"mouseClicked"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onMouseClicked(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
      for (Draggable draggable : Draggables.draggables.values()) {
         if (draggable.getModule().isEnable() && draggable.onClick(mouseX, mouseY, button)) {
            cir.setReturnValue(true);
            return;
         }
      }
   }

   @Inject(
      method = {"render"},
      at = {@At("HEAD")}
   )
   private void onRender(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
      MinecraftClient mc = MinecraftClient.getInstance();
      Window window = mc.getWindow();
      boolean leftPressed = GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), 0) == 1;
      if (this.Vortexum$leftPressed && !leftPressed) {
         for (Draggable draggable : Draggables.draggables.values()) {
            draggable.onRelease(0);
         }
      }

      this.Vortexum$leftPressed = leftPressed;

      for (Draggable draggable : Draggables.draggables.values()) {
         if (draggable.getModule().isEnable()) {
            draggable.onDraw(mouseX, mouseY, window, context.getMatrices());
         }
      }
   }

   @Inject(
      method = {"removed"},
      at = {@At("HEAD")}
   )
   private void onRemoved(CallbackInfo ci) {
      this.Vortexum$leftPressed = false;

      for (Draggable draggable : Draggables.draggables.values()) {
         draggable.onRelease(0);
      }

      try {
         Vortexum.INSTANCE.configStorage.saveConfig(Vortexum.INSTANCE.configStorage.currentConfig);
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }
}
