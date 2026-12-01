package dev.vortexum.modules.render;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.vortexum.core.Category;
import dev.vortexum.core.Module;
import dev.vortexum.render.VisualColor;
import dev.vortexum.settings.BooleanSetting;
import dev.vortexum.settings.IntegerSetting;
import dev.vortexum.settings.ModeSetting;
import dev.vortexum.settings.NumberSetting;
import dev.vortexum.settings.Setting;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

/** Custom crosshair drawn instead of the vanilla one (first person only). */
public class Crosshair extends Module {
   public static Crosshair INSTANCE = new Crosshair();
   private final ModeSetting style = new ModeSetting("Стиль", "Крест", "Крест", "Крест с точкой", "Точка", "Круг", "Уголки", "Т-образный");
   private final NumberSetting length = new NumberSetting("Длина", 6.0F, 1.0F, 20.0F, 0.5F);
   private final NumberSetting gap = new NumberSetting("Отступ", 3.0F, 0.0F, 15.0F, 0.5F);
   private final NumberSetting thickness = new NumberSetting("Толщина", 2.0F, 1.0F, 6.0F, 0.5F);
   private final BooleanSetting dynamic = new BooleanSetting("Динамика", true);
   private final NumberSetting dynamicStrength = new NumberSetting("Сила динамики", 1.0F, 0.2F, 3.0F, 0.1F).visible(this.dynamic::isState);
   private final BooleanSetting outline = new BooleanSetting("Обводка", true);
   private final BooleanSetting spin = new BooleanSetting("Вращение", false);
   private final NumberSetting spinSpeed = new NumberSetting("Скорость вращения", 90.0F, 10.0F, 720.0F, 10.0F).visible(this.spin::isState);
   private final BooleanSetting cooldown = new BooleanSetting("Индикатор атаки", true);
   private final ModeSetting colorMode = new ModeSetting("Цвет", VisualColor.THEME, VisualColor.MODES);
   private final IntegerSetting customColor = new IntegerSetting("Свой цвет", 0xFFFFFFFF).visible(() -> this.colorMode.is(VisualColor.CUSTOM));
   private final BooleanSetting targetColor = new BooleanSetting("Цвет при наведении", true);
   private final IntegerSetting targetCustomColor = new IntegerSetting("Цвет наведения", 0xFFFF4A4A).visible(this.targetColor::isState);
   private float spread;
   private long lastFrame;

   public Crosshair() {
      super("Crosshair", "Кастомный прицел", Category.RENDER);
      this.addSettings(new Setting[]{
         this.style, this.length, this.gap, this.thickness, this.dynamic, this.dynamicStrength, this.outline, this.spin, this.spinSpeed,
         this.cooldown, this.colorMode, this.customColor, this.targetColor, this.targetCustomColor
      });
   }

   /** Called from InGameHud#renderCrosshair. Returns true when the vanilla crosshair must be skipped. */
   public boolean renderCrosshair(DrawContext context) {
      if (mc.player == null || mc.options == null || !mc.options.getPerspective().isFirstPerson()) {
         return this.isEnable();
      }

      long now = System.currentTimeMillis();
      float frame = this.lastFrame == 0L ? 0.016F : MathHelper.clamp((float)(now - this.lastFrame) / 1000.0F, 0.0F, 0.1F);
      this.lastFrame = now;
      float target = 0.0F;
      if (this.dynamic.isState()) {
         Vec3d v = mc.player.getVelocity();
         target = (float)Math.sqrt(v.x * v.x + v.z * v.z) * 14.0F;
         if (!mc.player.isOnGround()) {
            target += 3.0F;
         }

         if (mc.player.isSneaking()) {
            target -= 1.5F;
         }

         target = Math.max(-this.gap.get(), target * this.dynamicStrength.get());
      }

      this.spread = MathHelper.lerp(Math.min(1.0F, frame * 12.0F), this.spread, target);
      float scale = (float)mc.getWindow().getScaleFactor();
      float px = Math.max(1.0F, scale / 2.0F);
      float len = this.length.get() * px;
      float g = (this.gap.get() + this.spread) * px;
      float th = this.thickness.get() * px;
      boolean onTarget = this.targetColor.isState() && mc.targetedEntity != null;
      int color = onTarget ? 0xFF000000 | this.targetCustomColor.getValue() : VisualColor.pick(this.colorMode.getCurrent(), this.customColor.getValue(), 0);
      int outlineColor = 0xB0000000;
      context.draw();
      MatrixStack matrices = context.getMatrices();
      matrices.push();
      matrices.translate((float)context.getScaledWindowWidth() / 2.0F, (float)context.getScaledWindowHeight() / 2.0F, 0.0F);
      matrices.scale(1.0F / scale, 1.0F / scale, 1.0F);
      matrices.push();
      if (this.spin.isState()) {
         matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float)(now % 3600000L) / 1000.0F * this.spinSpeed.get()));
      }

      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      RenderSystem.disableCull();
      RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
      BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      Matrix4f m = matrices.peek().getPositionMatrix();
      if (this.outline.isState()) {
         this.shape(buffer, m, len, g, th, px, outlineColor, px);
      }

      this.shape(buffer, m, len, g, th, px, color, 0.0F);
      matrices.pop();
      if (this.cooldown.isState()) {
         float progress = mc.player.getAttackCooldownProgress(0.0F);
         if (progress < 1.0F) {
            Matrix4f m2 = matrices.peek().getPositionMatrix();
            float w = Math.max(8.0F * px, (len + g) * 2.0F);
            float y = g + len + 4.0F * px;
            float h = Math.max(1.0F, px);
            quad(buffer, m2, -w / 2.0F - px, y - px, w / 2.0F + px, y + h + px, outlineColor);
            quad(buffer, m2, -w / 2.0F, y, -w / 2.0F + w * progress, y + h, color);
         }
      }

      BuiltBuffer built = buffer.endNullable();
      if (built != null) {
         BufferRenderer.drawWithGlobalProgram(built);
      }

      RenderSystem.enableCull();
      RenderSystem.disableBlend();
      matrices.pop();
      return true;
   }

   private void shape(BufferBuilder b, Matrix4f m, float len, float g, float th, float px, int c, float o) {
      float h = th / 2.0F;
      String s = this.style.getCurrent();
      switch (s) {
         case "Точка":
            quad(b, m, -h - o, -h - o, h + o, h + o, c);
            break;
         case "Круг":
            ring(b, m, g + len * 0.5F, th, o, c);
            if (g > th) {
               quad(b, m, -h - o, -h - o, h + o, h + o, c);
            }
            break;
         case "Уголки": {
            float r = g + len;
            for (int sx = -1; sx <= 1; sx += 2) {
               for (int sy = -1; sy <= 1; sy += 2) {
                  float cx = (float)sx * r;
                  float cy = (float)sy * r;
                  rect(b, m, cx, cy - (float)sy * len * 0.6F, cx - (float)sx * th, cy, c, o);
                  rect(b, m, cx - (float)sx * len * 0.6F, cy, cx, cy - (float)sy * th, c, o);
               }
            }
            break;
         }
         default: {
            boolean top = !s.equals("Т-образный");
            rect(b, m, -h, -g - len, h, -g, c, o, top);
            rect(b, m, -h, g, h, g + len, c, o, true);
            rect(b, m, -g - len, -h, -g, h, c, o, true);
            rect(b, m, g, -h, g + len, h, c, o, true);
            if (s.equals("Крест с точкой")) {
               quad(b, m, -h - o, -h - o, h + o, h + o, c);
            }
         }
      }
   }

   private static void rect(BufferBuilder b, Matrix4f m, float x1, float y1, float x2, float y2, int c, float o, boolean draw) {
      if (draw) {
         rect(b, m, x1, y1, x2, y2, c, o);
      }
   }

   private static void rect(BufferBuilder b, Matrix4f m, float x1, float y1, float x2, float y2, int c, float o) {
      quad(b, m, Math.min(x1, x2) - o, Math.min(y1, y2) - o, Math.max(x1, x2) + o, Math.max(y1, y2) + o, c);
   }

   private static void quad(BufferBuilder b, Matrix4f m, float x1, float y1, float x2, float y2, int c) {
      b.vertex(m, x1, y2, 0.0F).color(c);
      b.vertex(m, x2, y2, 0.0F).color(c);
      b.vertex(m, x2, y1, 0.0F).color(c);
      b.vertex(m, x1, y1, 0.0F).color(c);
   }

   private static void ring(BufferBuilder b, Matrix4f m, float radius, float th, float o, int c) {
      float inner = Math.max(0.0F, radius - th / 2.0F - o);
      float outer = radius + th / 2.0F + o;
      int seg = 48;
      for (int i = 0; i < seg; i++) {
         double a1 = Math.PI * 2.0 * (double)i / (double)seg;
         double a2 = Math.PI * 2.0 * (double)(i + 1) / (double)seg;
         float c1 = (float)Math.cos(a1);
         float s1 = (float)Math.sin(a1);
         float c2 = (float)Math.cos(a2);
         float s2 = (float)Math.sin(a2);
         b.vertex(m, c1 * inner, s1 * inner, 0.0F).color(c);
         b.vertex(m, c1 * outer, s1 * outer, 0.0F).color(c);
         b.vertex(m, c2 * outer, s2 * outer, 0.0F).color(c);
         b.vertex(m, c2 * inner, s2 * inner, 0.0F).color(c);
      }
   }
}
