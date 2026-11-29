package dev.vortexum.modules.render;


import dev.vortexum.core.Module;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;

import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventRender;

public class ShaderHands extends Module {
   public static ShaderHands INSTANCE = new ShaderHands();
   private static final ShaderHandsRenderer RENDERER = ShaderHandsRenderer.getInstance();
   public final ModeSetting mode;
   public final NumberSetting waveSpeed;
   public final NumberSetting waveScale;
   public final NumberSetting outline;
   public final NumberSetting glow;
   public final NumberSetting fill;
   public final NumberSetting alpha;

   public ShaderHands() {
      super("ShaderHands", "Красивый Шейдер на руки и предметы", Category.RENDER);
      this.mode = new ModeSetting("Режим", "Свечение", new String[]{"Свечение", "Красивый"});
      this.waveSpeed = new NumberSetting("Скорость волн", 1.2F, 0.1F, 5.0F, 0.1F)
         .visible(() -> this.mode.is("Красивый"));
      this.waveScale = new NumberSetting("Частота волн", 1.0F, 1.0F, 3.0F, 0.1F)
         .visible(() -> this.mode.is("Красивый"));
      this.outline = new NumberSetting("Ширина обводки", 1.2F, 0.1F, 5.0F, 0.1F);
      this.glow = new NumberSetting("Сила свечения", 1.0F, 0.0F, 5.0F, 0.1F);
      this.fill = new NumberSetting("Заливка", 0.6F, 0.0F, 1.0F, 0.01F);
      this.alpha = new NumberSetting("Прозрачность", 1.0F, 0.0F, 1.0F, 0.05F);
      this.addSettings(new Setting[]{
         this.mode,
         this.waveSpeed,
         this.waveScale,
         this.outline,
         this.glow,
         this.fill,
         this.alpha
      });
   }

   @Override
   public void onDisable() {
      RENDERER.invalidateState();
      super.onDisable();
   }

   @EventLink(
      priority = 0
   )
   public void onRender2D(
      EventRender.Default val
   ) {
      if (this.isEnable()) {
         RENDERER.renderOverlayIfPending();
      }
   }
}
