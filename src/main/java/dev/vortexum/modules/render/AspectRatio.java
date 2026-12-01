package dev.vortexum.modules.render;

import dev.vortexum.core.Category;
import dev.vortexum.core.Module;
import dev.vortexum.settings.ModeSetting;
import dev.vortexum.settings.NumberSetting;
import dev.vortexum.settings.Setting;

/** "Stretched resolution": renders the world with another aspect ratio stretched over the window. */
public class AspectRatio extends Module {
   public static AspectRatio INSTANCE = new AspectRatio();
   private final ModeSetting preset = new ModeSetting("Соотношение", "4:3", "4:3", "5:4", "16:10", "1:1", "Своё");
   private final NumberSetting custom = new NumberSetting("Своё значение", 1.33F, 0.5F, 3.0F, 0.01F).visible(() -> this.preset.is("Своё"));

   public AspectRatio() {
      super("AspectRatio", "Растянутое разрешение (4:3 и др.)", Category.RENDER);
      this.addSettings(new Setting[]{this.preset, this.custom});
   }

   public float getRatio() {
      String p = this.preset.getCurrent();
      switch (p) {
         case "5:4":
            return 1.25F;
         case "16:10":
            return 1.6F;
         case "1:1":
            return 1.0F;
         case "Своё":
            return this.custom.get();
         default:
            return 4.0F / 3.0F;
      }
   }
}
