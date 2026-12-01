package dev.vortexum.modules.render;

import dev.vortexum.core.Category;
import dev.vortexum.core.Module;
import dev.vortexum.settings.ModeSetting;
import dev.vortexum.settings.NumberSetting;
import dev.vortexum.settings.Setting;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;

/** Size, rotation and idle animation of items in first person (positions stay in ViewModel). */
public class HandTweaks extends Module {
   public static HandTweaks INSTANCE = new HandTweaks();
   private final ModeSetting hands = new ModeSetting("Руки", "Обе", "Обе", "Правая", "Левая");
   private final NumberSetting scale = new NumberSetting("Размер предмета", 1.0F, 0.3F, 2.0F, 0.05F);
   private final NumberSetting rotX = new NumberSetting("Поворот X", 0.0F, -180.0F, 180.0F, 1.0F);
   private final NumberSetting rotY = new NumberSetting("Поворот Y", 0.0F, -180.0F, 180.0F, 1.0F);
   private final NumberSetting rotZ = new NumberSetting("Поворот Z", 0.0F, -180.0F, 180.0F, 1.0F);
   private final ModeSetting idle = new ModeSetting("Анимация", "Нет", "Нет", "Вращение", "Качание", "Парение");
   private final NumberSetting idleSpeed = new NumberSetting("Скорость анимации", 1.0F, 0.1F, 5.0F, 0.1F).visible(() -> !this.idle.is("Нет"));

   public HandTweaks() {
      super("HandTweaks", "Размер, поворот и анимация предметов в руке", Category.RENDER);
      this.addSettings(new Setting[]{this.hands, this.scale, this.rotX, this.rotY, this.rotZ, this.idle, this.idleSpeed});
   }

   /** Applied right before the held item model is drawn, so it pivots around the item itself. */
   public void apply(MatrixStack matrices, Hand hand) {
      if (this.hands.is("Правая") && hand != Hand.MAIN_HAND || this.hands.is("Левая") && hand != Hand.OFF_HAND) {
         return;
      }

      float t = (float)(System.currentTimeMillis() % 3600000L) / 1000.0F * this.idleSpeed.get();
      String mode = this.idle.getCurrent();
      if (mode.equals("Парение")) {
         matrices.translate(0.0F, (float)Math.sin((double)t * 2.0) * 0.04F, 0.0F);
      }

      float s = this.scale.get();
      matrices.scale(s, s, s);
      matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(this.rotX.get()));
      matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(this.rotY.get()));
      matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(this.rotZ.get()));
      if (mode.equals("Вращение")) {
         matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(t * 180.0F % 360.0F));
      } else if (mode.equals("Качание")) {
         matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float)Math.sin((double)t * 3.0) * 12.0F));
      }
   }
}
