package dev.vortexum.mixin;

import dev.vortexum.Vortexum;
import net.minecraft.client.main.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Main.class})
public class MainMixin {
   @Inject(
      method = {"main"},
      at = {@At("HEAD")}
   )
   private static void onMain(String[] args, CallbackInfo ci) {
      if (Vortexum.INSTANCE.isServer) {
         try {
            Vortexum.INSTANCE.closeMinecraft();
         } catch (Exception var3) {
            var3.printStackTrace();
         }

         Vortexum.INSTANCE.isServer = false;
      }
   }
}
