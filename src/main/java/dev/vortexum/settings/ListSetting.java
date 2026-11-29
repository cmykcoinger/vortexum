package dev.vortexum.settings;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


import dev.vortexum.Vortexum;
import java.util.List;
import java.util.function.Supplier;

public class ListSetting extends Setting {
   public ListSetting(
      String str
   ) {
      super(
         str
      );
   }

   public List<Theme> getThemes() {
      return (List<Theme>)(Vortexum.INSTANCE != null && Vortexum.INSTANCE.themeStorage != null
         ? Vortexum.INSTANCE.themeStorage.getThemeList()
         : List.of());
   }

   public Theme getValue() {
      return Vortexum.INSTANCE != null && Vortexum.INSTANCE.themeStorage != null ? Vortexum.INSTANCE.themeStorage.getThemes() : null;
   }

   public void setValue(
      Theme val
   ) {
      if (Vortexum.INSTANCE != null
         && Vortexum.INSTANCE.themeStorage != null
         && val
            != null) {
         Vortexum.INSTANCE
            .themeStorage
            .setThemes(
               val
            );
         if (val.getTheme()
                  .color
               != null
            && val.getTheme()
                  .color.length
               > 0) {
            int color2 = val.getTheme()
               .color[0];
            int color3 = val.getTheme()
                     .color.length
                  > 1
               ? val.getTheme()
                  .color[1]
               : -15921904;
            val.getTheme()
               .applyDefaultsFromColors(
                  color2,
                  color3
               );
         }

         try {
            if (Vortexum.INSTANCE.configStorage != null) {
               Vortexum.INSTANCE.configStorage.saveGlobals();
            }
         } catch (Exception var4) {
         }
      }
   }

   public ListSetting visible(
      Supplier<Boolean> val
   ) {
      this.visible = val;
      return this;
   }
}
