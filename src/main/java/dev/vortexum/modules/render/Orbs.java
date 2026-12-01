package dev.vortexum.modules.render;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.Event3DRender;
import dev.vortexum.core.Category;
import dev.vortexum.core.Module;
import dev.vortexum.render.VisualColor;
import dev.vortexum.settings.BooleanSetting;
import dev.vortexum.settings.IntegerSetting;
import dev.vortexum.settings.ModeSetting;
import dev.vortexum.settings.NumberSetting;
import dev.vortexum.settings.Setting;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

/** Glowing orbs that circle around your own player, with fading tails. */
public class Orbs extends Module {
   public static Orbs INSTANCE = new Orbs();
   private final ModeSetting mode = new ModeSetting("Режим", "Кольцо", "Кольцо", "Атом", "Спираль");
   private final NumberSetting count = new NumberSetting("Количество", 4.0F, 1.0F, 12.0F, 1.0F);
   private final NumberSetting radius = new NumberSetting("Радиус", 0.8F, 0.3F, 2.5F, 0.05F);
   private final NumberSetting height = new NumberSetting("Высота", 1.0F, 0.0F, 2.2F, 0.05F);
   private final NumberSetting speed = new NumberSetting("Скорость", 1.0F, 0.1F, 5.0F, 0.1F);
   private final NumberSetting size = new NumberSetting("Размер", 0.12F, 0.04F, 0.5F, 0.01F);
   private final NumberSetting wave = new NumberSetting("Волна", 0.15F, 0.0F, 0.8F, 0.01F).visible(() -> !this.mode.is("Спираль"));
   private final BooleanSetting tail = new BooleanSetting("Хвост", true);
   private final NumberSetting tailLength = new NumberSetting("Длина хвоста", 10.0F, 2.0F, 30.0F, 1.0F).visible(this.tail::isState);
   private final BooleanSetting firstPerson = new BooleanSetting("От первого лица", false);
   private final ModeSetting colorMode = new ModeSetting("Цвет", VisualColor.THEME, VisualColor.MODES);
   private final IntegerSetting customColor = new IntegerSetting("Свой цвет", 0xFF66CCFF).visible(() -> this.colorMode.is(VisualColor.CUSTOM));

   public Orbs() {
      super("Orbs", "Светящиеся сферы вокруг игрока", Category.RENDER);
      this.addSettings(new Setting[]{
         this.mode, this.count, this.radius, this.height, this.speed, this.size, this.wave, this.tail, this.tailLength, this.firstPerson,
         this.colorMode, this.customColor
      });
   }

   @EventLink
   public void onRender3D(Event3DRender event) {
      if (mc.player == null || mc.world == null || mc.player.isInvisible()) {
         return;
      }

      if (mc.options.getPerspective().isFirstPerson() && !this.firstPerson.isState()) {
         return;
      }

      float tickDelta = event.getTickDelta();
      Vec3d cam = event.getCamera().getPos();
      Vec3d base = mc.player.getLerpedPos(tickDelta);
      Quaternionf rotation = event.getCamera().getRotation();
      MatrixStack matrices = event.getMatrices();
      double time = (double)(System.currentTimeMillis() % 3600000L) / 1000.0 * (double)this.speed.get();
      int orbs = (int)this.count.get();
      int steps = this.tail.isState() ? (int)this.tailLength.get() : 0;
      RenderSystem.enableBlend();
      RenderSystem.blendFunc(770, 1);
      RenderSystem.enableDepthTest();
      RenderSystem.depthMask(false);
      RenderSystem.disableCull();
      RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
      BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);

      for (int i = 0; i < orbs; i++) {
         int color = VisualColor.pick(this.colorMode.getCurrent(), this.customColor.getValue(), i * 360 / Math.max(1, orbs));
         for (int k = steps; k >= 0; k--) {
            float fade = 1.0F - (float)k / (float)(steps + 1);
            Vec3d p = this.orbit(i, orbs, time - (double)k * 0.03);
            double x = base.x + p.x - cam.x;
            double y = base.y + p.y - cam.y;
            double z = base.z + p.z - cam.z;
            float s = this.size.get() * (k == 0 ? 1.0F : 0.35F + 0.55F * fade);
            matrices.push();
            matrices.translate(x, y, z);
            matrices.multiply(rotation);
            Matrix4f m = matrices.peek().getPositionMatrix();
            glow(buffer, m, s * 2.2F, VisualColor.withAlpha(color, 0.35F * fade), VisualColor.withAlpha(color, 0.0F));
            if (k == 0) {
               glow(buffer, m, s * 0.55F, 0xE6FFFFFF, VisualColor.withAlpha(color, 0.8F));
            }

            matrices.pop();
         }
      }

      BuiltBuffer built = buffer.endNullable();
      if (built != null) {
         BufferRenderer.drawWithGlobalProgram(built);
      }

      RenderSystem.enableCull();
      RenderSystem.depthMask(true);
      RenderSystem.defaultBlendFunc();
      RenderSystem.disableBlend();
   }

   private Vec3d orbit(int index, int total, double time) {
      double r = (double)this.radius.get();
      double phase = Math.PI * 2.0 * (double)index / (double)total;
      double angle = time * 2.4 + phase;
      double h = (double)this.height.get();
      String current = this.mode.getCurrent();
      if (current.equals("Атом")) {
         double tilt = Math.PI * (double)index / (double)total;
         double lx = Math.cos(angle) * r;
         double ly = Math.sin(angle) * r * 0.55;
         double lz = Math.sin(angle) * r;
         double rx = lx * Math.cos(tilt) - lz * Math.sin(tilt);
         double rz = lx * Math.sin(tilt) + lz * Math.cos(tilt);
         return new Vec3d(rx, h + ly * Math.cos(tilt * 2.0) + Math.sin(time * 1.7 + phase) * (double)this.wave.get() * 0.5, rz);
      } else if (current.equals("Спираль")) {
         double t = (time * 0.35 + (double)index / (double)total) % 1.0;
         double y = t * 2.0;
         double shrink = 1.0 - Math.abs(t - 0.5) * 0.6;
         return new Vec3d(Math.cos(angle * 1.5) * r * shrink, y, Math.sin(angle * 1.5) * r * shrink);
      } else {
         return new Vec3d(Math.cos(angle) * r, h + Math.sin(time * 2.0 + phase * 2.0) * (double)this.wave.get(), Math.sin(angle) * r);
      }
   }

   private static void glow(BufferBuilder b, Matrix4f m, float radius, int center, int edge) {
      int seg = 16;
      for (int j = 0; j < seg; j++) {
         double a1 = Math.PI * 2.0 * (double)j / (double)seg;
         double a2 = Math.PI * 2.0 * (double)(j + 1) / (double)seg;
         b.vertex(m, 0.0F, 0.0F, 0.0F).color(center);
         b.vertex(m, (float)Math.cos(a1) * radius, (float)Math.sin(a1) * radius, 0.0F).color(edge);
         b.vertex(m, (float)Math.cos(a2) * radius, (float)Math.sin(a2) * radius, 0.0F).color(edge);
      }
   }
}
