package dev.vortexum.clickgui;

import dev.vortexum.animation.Animation;
import dev.vortexum.animation.Easing;
import dev.vortexum.api.utils.render.fonts.msdf.Font;
import dev.vortexum.core.Category;
import dev.vortexum.core.Module;
import dev.vortexum.core.ModuleManager;
import dev.vortexum.render.ColorUtil;
import dev.vortexum.render.ScissorStack;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

/**
 * Область модулей в окне ClickGUI: две колонки, плавная прокрутка, подсветка при наведении.
 * Сами модули и их настройки рисуют существующие {@link ModuleComponent} и компоненты настроек.
 */
public class ModuleListView implements ModuleHost {
   public static final float HEADER_H = 16.5F;
   private static final float GAP = 6.0F;

   private final ClickGuiWindowScreen screen;
   private final Map<Category, List<ModuleComponent>> byCategory = new EnumMap<>(Category.class);
   private final List<ModuleComponent> all = new ArrayList<>();
   private final Animation alpha = new Animation(Easing.QUINTIC_OUT, 250L);
   private final Animation scrollAnim = new Animation(Easing.QUINTIC_OUT, 320L);
   private final Animation scrollbarAnim = new Animation(Easing.CUBIC_OUT, 200L);
   private List<ModuleComponent> visible = Collections.emptyList();
   private ModuleComponent hovered;
   private float x;
   private float y;
   private float width;
   private float height;
   private float scroll;
   private float maxScroll;

   public ModuleListView(ClickGuiWindowScreen screen) {
      this.screen = screen;
      for (Category category : Category.values()) {
         this.byCategory.put(category, new ArrayList<>());
      }

      if (ModuleManager.INSTANCE != null) {
         List<Module> modules = new ArrayList<>(ModuleManager.INSTANCE.getObject());
         modules.sort(Comparator.comparing(m -> m.getName().toLowerCase()));
         for (Module module : modules) {
            if (module.isHidden() || module.getCategory() == null || module.getCategory().isThemesPanel()) {
               continue;
            }

            ModuleComponent component = new ModuleComponent(module, this);
            this.byCategory.get(module.getCategory()).add(component);
            this.all.add(component);
         }
      }
   }

   public List<ModuleComponent> getModules(Category category) {
      return this.byCategory.getOrDefault(category, Collections.emptyList());
   }

   public List<ModuleComponent> getAll() {
      return this.all;
   }

   /** Совпадает ли модуль с поисковым запросом (без учёта регистра и пробелов). */
   public static boolean matches(Module module, String query) {
      String q = query.replace(" ", "").toLowerCase();
      if (q.isEmpty()) {
         return true;
      }

      String name = module.getName().replace(" ", "").toLowerCase();
      String display = module.getDisplayName() == null ? "" : module.getDisplayName().replace(" ", "").toLowerCase();
      return name.contains(q) || display.contains(q);
   }

   public List<ModuleComponent> search(String query) {
      List<ModuleComponent> result = new ArrayList<>();
      for (ModuleComponent component : this.all) {
         if (matches(component.getModule(), query)) {
            result.add(component);
         }
      }

      return result;
   }

   public void setVisible(List<ModuleComponent> modules, boolean resetScroll) {
      this.visible = modules;
      if (resetScroll) {
         this.scroll = 0.0F;
         this.scrollAnim.setValue(0.0F);
      }
   }

   public void setBounds(float x, float y, float width, float height) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
   }

   private static float settingsHeight(ModuleComponent module) {
      if (module.getAnimation().getValue() <= 0.01F) {
         return 0.0F;
      }

      float total = 0.0F;
      for (GuiComponent setting : module.getComponents()) {
         float a = MathHelper.clamp(setting.getAlphaAnimSetting().getValue(), 0.0F, 1.0F);
         if (setting.isVisible() || a > 0.0F) {
            total += setting.getHeight() * a;
         }
      }

      return total;
   }

   private void clampScroll() {
      this.scroll = this.maxScroll > 0.0F ? MathHelper.clamp(this.scroll, -this.maxScroll, 0.0F) : 0.0F;
   }

   private boolean inView(double mx, double my) {
      return HoverUtil.isHovered(mx, my, this.x, this.y, this.width, this.height);
   }

   public void render(MatrixStack matrices, int mx, int my, float delta) {
      float a = MathHelper.clamp(this.alpha.getValue(), 0.0F, 1.0F);
      if (a < 0.01F) {
         return;
      }

      boolean mouseInView = this.inView(mx, my);
      this.clampScroll();
      this.scrollAnim.run(this.scroll);
      float colW = (this.width - GAP) / 2.0F;
      float[] colY = new float[]{0.0F, 0.0F};
      int theme = ColorUtil.getThemeColor();
      this.hovered = null;
      ScissorStack.push();

      for (int i = 0; i < this.visible.size(); i++) {
         ModuleComponent module = this.visible.get(i);
         int col = i % 2;
         module.setX(this.x + col * (colW + GAP));
         module.setY(this.y + colY[col] + this.scrollAnim.getValue());
         module.setWidth(colW);
         module.setHeight(HEADER_H + settingsHeight(module) * module.getAnimation().getValue());
         ScissorStack.setFromComponentCoordinates(this.x, this.y, this.width, this.height);
         module.render(matrices, mx, my, delta);
         ScissorStack.setFromComponentCoordinates(this.x, this.y, this.width, this.height);

         float hover = MathHelper.clamp(module.getHoveranim().getValue(), 0.0F, 1.0F);
         if (hover > 0.01F) {
            ClickGuiWindowScreen.fill(matrices, module.getX(), module.getY(), module.getWidth(), HEADER_H, 3.5F,
               ColorUtil.rgba(255, 255, 255, (int)(20.0F * hover * a)));
            ClickGuiWindowScreen.fill(matrices, module.getX() + 3.0F, module.getY() + HEADER_H - 1.5F,
               (module.getWidth() - 6.0F) * hover, 1.0F, 0.5F, ColorUtil.setAlphaColor(theme, (int)(200.0F * hover * a)));
         }

         if (mouseInView && module.isHovered()) {
            this.hovered = module;
         }

         colY[col] += module.getHeight() + GAP;
      }

      float contentH = Math.max(colY[0], colY[1]) - GAP;
      this.maxScroll = Math.max(0.0F, contentH - this.height);
      ScissorStack.unset();
      ScissorStack.pop();

      this.scrollbarAnim.run(this.maxScroll > 0.0F);
      float sb = this.scrollbarAnim.getValue();
      if (sb > 0.01F && this.maxScroll > 0.0F) {
         float thumbH = Math.max(18.0F, this.height * this.height / (this.height + this.maxScroll));
         float progress = MathHelper.clamp(-this.scrollAnim.getValue() / this.maxScroll, 0.0F, 1.0F);
         float barX = this.x + this.width + 4.0F;
         ClickGuiWindowScreen.fill(matrices, barX, this.y, 2.0F, this.height, 1.0F, ColorUtil.rgba(255, 255, 255, (int)(12.0F * sb * a)));
         ClickGuiWindowScreen.fill(matrices, barX, this.y + (this.height - thumbH) * progress, 2.0F, thumbH, 1.0F,
            ColorUtil.setAlphaColor(theme, (int)(190.0F * sb * a)));
      }

      if (this.visible.isEmpty()) {
         Font font = ClickGuiWindowScreen.font(14, "semibold", "medium", "sf_regular");
         if (font != null) {
            String text = "Ничего не найдено";
            float tw = font.getStringWidth(text);
            GuiComponent.drawText(matrices, font, text, this.x + (this.width - tw) / 2.0F, this.y + this.height / 2.0F - 8.0F,
               ColorUtil.rgba(150, 150, 165, (int)(255.0F * a)));
         }
      }
   }

   public void mouseClicked(double mx, double my, int button) {
      if (this.inView(mx, my)) {
         for (ModuleComponent module : this.visible) {
            module.mouseClicked(mx, my, button);
         }
      }
   }

   public void mouseReleased(double mx, double my, int button) {
      for (ModuleComponent module : this.visible) {
         module.mouseReleased(mx, my, button);
      }
   }

   public boolean mouseScrolled(double mx, double my, double vertical) {
      if (!this.inView(mx, my)) {
         return false;
      }

      this.scroll += (float)(vertical * 30.0);
      this.clampScroll();
      return true;
   }

   public void keyPressed(int key, int scan, int mods) {
      for (ModuleComponent module : this.visible) {
         module.keyPressed(key, scan, mods);
      }
   }

   public void charTyped(char chr, int mods) {
      for (ModuleComponent module : this.visible) {
         module.charTyped(chr, mods);
      }
   }

   /** Ждёт ли какой-нибудь модуль или настройка нажатия клавиши для бинда. */
   public boolean isBinding() {
      for (ModuleComponent module : this.all) {
         if (module.isBinding()) {
            return true;
         }

         for (GuiComponent setting : module.getComponents()) {
            if (setting instanceof KeybindComponent keybind && keybind.isBinding()) {
               return true;
            }

            if (setting instanceof BooleanComponent bool && bool.isBinding()) {
               return true;
            }
         }
      }

      return false;
   }

   public ModuleComponent getHovered() {
      return this.hovered;
   }

   @Override
   public Animation getAnimationAlpha() {
      return this.alpha;
   }

   @Override
   public float getClipTop() {
      return this.y;
   }

   @Override
   public float getClipBottom() {
      return this.y + this.height;
   }

   @Override
   public ApplycolorsHelper getThemeManager() {
      return this.screen.getThemeManager();
   }
}
