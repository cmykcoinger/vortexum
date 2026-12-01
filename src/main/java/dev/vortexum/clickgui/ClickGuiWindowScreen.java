package dev.vortexum.clickgui;

import dev.vortexum.animation.Animation;
import dev.vortexum.animation.Easing;
import dev.vortexum.api.utils.render.fonts.msdf.Font;
import dev.vortexum.api.utils.render.fonts.msdf.Fonts;
import dev.vortexum.core.Category;
import dev.vortexum.core.IMinecraft;
import dev.vortexum.render.ColorUtil;
import dev.vortexum.render.Render2D;
import dev.vortexum.utils.PlaysoundHelper;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

/**
 * ClickGUI одним окном: вкладки категорий слева, поиск модулей сверху,
 * плавное открытие/закрытие и анимации наведения. Открывается на Right Shift.
 */
public class ClickGuiWindowScreen extends Screen implements IMinecraft {
   private static final float MAX_W = 470.0F;
   private static final float MAX_H = 300.0F;
   private static final float SIDEBAR_W = 108.0F;
   private static final float PAD = 12.0F;
   private static final float TAB_H = 21.0F;
   private static final float TAB_GAP = 3.0F;
   private static final float TABS_TOP = 46.0F;
   private static final float SEARCH_W = 150.0F;
   private static final float SEARCH_H = 18.0F;
   private static final float FOOTER_H = 22.0F;
   private static final String HINT = "ЛКМ - вкл/выкл   ПКМ - настройки   СКМ - бинд";

   private static long arrowCursor;
   private static long beamCursor;
   private static long handCursor;

   private final List<Category> categories = new ArrayList<>();
   private final Map<Category, Animation> tabHover = new EnumMap<>(Category.class);
   private final ModuleListView list;
   private final SetboundsHelper searchField = new SetboundsHelper("Поиск модулей...");
   private final ApplycolorsHelper themeManager;
   private final Animation openAnim = new Animation(Easing.QUINTIC_OUT, 320L);
   private final Animation tabSwitchAnim = new Animation(Easing.QUINTIC_OUT, 280L);
   private final Animation indicatorAnim = new Animation(Easing.QUINTIC_OUT, 300L);
   private final Animation themesBtnHover = new Animation(Easing.QUINTIC_OUT, 200L);
   private final Animation configsBtnHover = new Animation(Easing.QUINTIC_OUT, 200L);
   private final Animation searchModeAnim = new Animation(Easing.QUINTIC_OUT, 250L);
   private Category selected;
   private String lastQuery = "";
   private boolean closing;
   private float winX;
   private float winY;
   private float winW;
   private float winH;

   public ClickGuiWindowScreen() {
      super(Text.of("ClickGui"));
      for (Category category : Category.values()) {
         if (!category.isThemesPanel()) {
            this.categories.add(category);
            this.tabHover.put(category, new Animation(Easing.QUINTIC_OUT, 200L));
         }
      }

      this.selected = this.categories.isEmpty() ? null : this.categories.get(0);
      this.list = new ModuleListView(this);
      this.themeManager = new ApplycolorsHelper(this);
      this.openAnim.reset(0.0F);
      this.tabSwitchAnim.reset(1.0F);
      this.indicatorAnim.reset(0.0F);
      this.refreshList(true);
   }

   /** Скруглённый прямоугольник; полностью прозрачный не рисуется (иначе шейдер красит его непрозрачным). */
   static void fill(MatrixStack matrices, float x, float y, float w, float h, float radius, int color) {
      if ((color >>> 24) != 0) {
         Render2D.drawRoundedRect(matrices, x, y, w, h, radius, color);
      }
   }

   static Font font(int size, String... names) {
      for (String name : names) {
         Font font = Fonts.getFont(name, size);
         if (font != null) {
            return font;
         }
      }

      return null;
   }

   private boolean searching() {
      return !this.searchField.isEmpty();
   }

   private void refreshList(boolean resetScroll) {
      if (this.searching()) {
         this.list.setVisible(this.list.search(this.searchField.getText()), resetScroll);
      } else if (this.selected != null) {
         this.list.setVisible(this.list.getModules(this.selected), resetScroll);
      }
   }

   private void selectCategory(Category category) {
      if (category != this.selected || this.searching()) {
         this.selected = category;
         this.searchField.text = "";
         this.lastQuery = "";
         this.tabSwitchAnim.reset(0.0F);
         this.refreshList(true);
      }
   }

   private float tabY(int index) {
      return this.winY + TABS_TOP + index * (TAB_H + TAB_GAP);
   }

   private float bottomButtonY(int fromBottom) {
      return this.winY + this.winH - PAD - (fromBottom + 1) * TAB_H - fromBottom * TAB_GAP;
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float delta) {
      if (mc == null || mc.getWindow() == null) {
         return;
      }

      this.openAnim.run(this.closing ? 0.0F : 1.0F);
      float open = MathHelper.clamp(this.openAnim.getValue(), 0.0F, 1.0F);
      if (this.closing && open < 0.05F) {
         mc.setScreen(null);
         return;
      }

      String query = this.searchField.getText();
      if (!query.equals(this.lastQuery)) {
         this.lastQuery = query;
         this.tabSwitchAnim.reset(0.0F);
         this.refreshList(true);
      } else {
         this.refreshList(false);
      }

      if (mc.world == null) {
         this.renderPanoramaBackground(context, delta);
      }

      CursorManager.reset();
      CursorManager.resetIBeam();
      CursorManager.resetClick();
      MatrixStack matrices = context.getMatrices();
      int sw = mc.getWindow().getScaledWidth();
      int sh = mc.getWindow().getScaledHeight();
      this.winW = Math.min(MAX_W, sw - 24.0F);
      this.winH = Math.min(MAX_H, sh - 24.0F);
      this.winX = (sw - this.winW) / 2.0F;
      this.winY = (sh - this.winH) / 2.0F + (1.0F - open) * 16.0F;
      int a255 = (int)(255.0F * open);
      int theme = ColorUtil.getThemeColor();
      int themeDark = ColorUtil.darken(theme, 0.5F);

      fill(matrices, 0.0F, 0.0F, sw, sh, 0.0F, ColorUtil.rgba(0, 0, 0, (int)(110.0F * open)));
      this.themeManager.setX(Math.max(6.0F, this.winX - this.themeManager.getWidth() - 10.0F));
      this.themeManager.setY(this.winY);
      this.themeManager.render(matrices, mouseX, mouseY, delta);

      if ((int)(140.0F * open) > 0) Render2D.drawShadow(matrices, this.winX, this.winY, this.winW, this.winH, 10.0F, 16.0F, ColorUtil.rgba(0, 0, 0, (int)(140.0F * open)));
      Render2D.drawBlur(matrices, this.winX, this.winY, this.winW, this.winH, 10.0F, 20.0F, ColorUtil.rgba(75, 75, 75, a255));
      fill(matrices, this.winX, this.winY, this.winW, this.winH, 10.0F, ColorUtil.rgba(12, 12, 16, (int)(236.0F * open)));
      fill(matrices, this.winX, this.winY, SIDEBAR_W, this.winH, 10.0F, ColorUtil.rgba(17, 17, 22, (int)(245.0F * open)));
      fill(matrices, this.winX + SIDEBAR_W - 10.0F, this.winY, 10.0F, this.winH, 0.0F, ColorUtil.rgba(17, 17, 22, (int)(245.0F * open)));
      fill(matrices, this.winX + SIDEBAR_W, this.winY + 8.0F, 1.0F, this.winH - 16.0F, 0.0F, ColorUtil.rgba(255, 255, 255, (int)(14.0F * open)));

      this.renderSidebar(matrices, mouseX, mouseY, open, theme, themeDark);
      this.renderContent(matrices, mouseX, mouseY, delta, open, theme);
      this.applyCursor();
   }

   private void renderSidebar(MatrixStack matrices, int mouseX, int mouseY, float open, int theme, int themeDark) {
      int a255 = (int)(255.0F * open);
      Font logo = font(20, "bold", "semibold", "sf_regular");
      if (logo != null) {
         float lx = this.winX + PAD;
         float ly = this.winY + 14.0F;
         logo.drawGradientStringHorizontal(matrices, "Vortexum", lx, ly + 3.5F - 0.126F * logo.getSize(),
            ColorUtil.setAlphaColor(theme, a255), ColorUtil.setAlphaColor(ColorUtil.interpolateColor(theme, -1, 0.55F), a255));
      }

      Font small = font(12, "medium", "semibold", "sf_regular");
      Font tabFont = font(15, "semibold", "medium", "sf_regular");
      int activeIndex = Math.max(0, this.categories.indexOf(this.selected));
      this.searchModeAnim.run(this.searching());
      float search = this.searchModeAnim.getValue();
      this.indicatorAnim.run((float)activeIndex);
      float indicatorAlpha = open * (1.0F - 0.7F * search);
      float ix = this.winX + 6.0F;
      float iy = this.tabY(0) + this.indicatorAnim.getValue() * (TAB_H + TAB_GAP);
      float iw = SIDEBAR_W - 12.0F;
      fill(matrices, ix, iy, iw, TAB_H, 5.0F, ColorUtil.setAlphaColor(theme, (int)(38.0F * indicatorAlpha)));
      if ((int)(255.0F * indicatorAlpha) > 0) Render2D.drawGradientRect(matrices, ix, iy + 4.0F, 2.5F, TAB_H - 8.0F, 1.25F,
         ColorUtil.setAlphaColor(theme, (int)(255.0F * indicatorAlpha)), ColorUtil.setAlphaColor(themeDark, (int)(255.0F * indicatorAlpha)), true);

      for (int i = 0; i < this.categories.size(); i++) {
         Category category = this.categories.get(i);
         float ty = this.tabY(i);
         boolean hovered = !this.closing && HoverUtil.isHovered(mouseX, mouseY, ix, ty, iw, TAB_H);
         Animation hover = this.tabHover.get(category);
         hover.run(hovered);
         if (hovered) {
            CursorManager.requestHand();
         }

         float h = hover.getValue();
         boolean active = category == this.selected && !this.searching();
         if (h > 0.01F && !active) {
            fill(matrices, ix, ty, iw, TAB_H, 5.0F, ColorUtil.rgba(255, 255, 255, (int)(12.0F * h * open)));
         }

         float lit = active ? 1.0F : 0.45F * h;
         int textColor = ColorUtil.interpolateColor(ColorUtil.rgba(140, 140, 155, a255), ColorUtil.rgba(255, 255, 255, a255), lit);
         if (tabFont != null) {
            GuiComponent.drawText(matrices, tabFont, category.getName(), ix + 10.0F + 2.0F * h, ty + TAB_H / 2.0F - 4.25F, textColor);
         }

         if (small != null) {
            String count = String.valueOf(this.list.getModules(category).size());
            float cw = small.getStringWidth(count);
            GuiComponent.drawText(matrices, small, count, ix + iw - 8.0F - cw, ty + TAB_H / 2.0F - 3.5F,
               ColorUtil.rgba(110, 110, 125, (int)(200.0F * open)));
         }
      }

      this.renderSideButton(matrices, mouseX, mouseY, open, theme, 1, "Темы", this.themesBtnHover, this.themeManager.isOpen());
      this.renderSideButton(matrices, mouseX, mouseY, open, theme, 0, "Конфиги", this.configsBtnHover, false);
   }

   private void renderSideButton(MatrixStack matrices, int mouseX, int mouseY, float open, int theme, int fromBottom, String label,
                                 Animation hoverAnim, boolean active) {
      float bx = this.winX + 6.0F;
      float by = this.bottomButtonY(fromBottom);
      float bw = SIDEBAR_W - 12.0F;
      boolean hovered = !this.closing && HoverUtil.isHovered(mouseX, mouseY, bx, by, bw, TAB_H);
      hoverAnim.run(hovered);
      if (hovered) {
         CursorManager.requestHand();
      }

      float h = hoverAnim.getValue();
      fill(matrices, bx, by, bw, TAB_H, 5.0F, ColorUtil.rgba(255, 255, 255, (int)((8.0F + 10.0F * h) * open)));
      if (active && (int)(160.0F * open) > 0) {
         Render2D.drawRoundedRectOutline(matrices, bx, by, bw, TAB_H, 5.0F, 1.0F,
            ColorUtil.setAlphaColor(theme, (int)(160.0F * open)), ColorUtil.setAlphaColor(theme, (int)(160.0F * open)),
            ColorUtil.setAlphaColor(theme, (int)(160.0F * open)), ColorUtil.setAlphaColor(theme, (int)(160.0F * open)));
      }

      Font f = font(14, "semibold", "medium", "sf_regular");
      if (f != null) {
         float tw = f.getStringWidth(label);
         int color = ColorUtil.interpolateColor(ColorUtil.rgba(170, 170, 185, (int)(255.0F * open)),
            ColorUtil.rgba(255, 255, 255, (int)(255.0F * open)), active ? 1.0F : h);
         GuiComponent.drawText(matrices, f, label, bx + (bw - tw) / 2.0F, by + TAB_H / 2.0F - 4.0F, color);
      }
   }

   private void renderContent(MatrixStack matrices, int mouseX, int mouseY, float delta, float open, int theme) {
      int a255 = (int)(255.0F * open);
      float cx = this.winX + SIDEBAR_W + PAD;
      float cw = this.winW - SIDEBAR_W - PAD * 2.0F;
      this.tabSwitchAnim.run(1.0F);
      float tab = MathHelper.clamp(this.tabSwitchAnim.getValue(), 0.0F, 1.0F);

      Font title = font(18, "bold", "semibold", "sf_regular");
      Font small = font(12, "medium", "semibold", "sf_regular");
      String header = this.searching() ? "Поиск" : (this.selected == null ? "" : this.selected.getName());
      if (title != null) {
         GuiComponent.drawText(matrices, title, header, cx, this.winY + 11.0F, ColorUtil.rgba(255, 255, 255, a255));
      }

      if (small != null) {
         GuiComponent.drawText(matrices, small, modulesLabel(this.visibleCount()), cx, this.winY + 25.0F,
            ColorUtil.rgba(120, 120, 135, (int)(220.0F * open)));
      }

      float searchW = Math.min(SEARCH_W, cw * 0.5F);
      this.searchField.setBounds(cx + cw - searchW, this.winY + PAD, searchW, SEARCH_H);
      this.searchField.setAlpha(open);
      this.searchField.render(matrices, mouseX, mouseY, delta);

      float listTop = this.winY + 40.0F;
      float listH = this.winH - 40.0F - FOOTER_H;
      this.list.getAnimationAlpha().setValue(open * tab);
      this.list.setBounds(cx, listTop + (1.0F - tab) * 8.0F, cw - 6.0F, listH - (1.0F - tab) * 8.0F);
      this.list.render(matrices, mouseX, mouseY, delta);

      fill(matrices, cx, this.winY + this.winH - FOOTER_H, cw, 1.0F, 0.0F, ColorUtil.rgba(255, 255, 255, (int)(12.0F * open)));
      if (small != null) {
         String footer = HINT;
         ModuleComponent hovered = this.list.getHovered();
         if (hovered != null) {
            String description = hovered.getModule().getDisplayDescription();
            if (description != null && !description.isEmpty() && !"NULLABLE".equalsIgnoreCase(description)) {
               footer = description;
            }
         }

         GuiComponent.drawTextScrolling(matrices, small, footer, cx, this.winY + this.winH - FOOTER_H + 8.0F, cw,
            ColorUtil.rgba(135, 135, 150, (int)(230.0F * open)));
      }
   }

   private int visibleCount() {
      return this.searching() ? this.list.search(this.searchField.getText()).size()
         : (this.selected == null ? 0 : this.list.getModules(this.selected).size());
   }

   static String modulesLabel(int n) {
      int mod10 = n % 10;
      int mod100 = n % 100;
      String word;
      if (mod10 == 1 && mod100 != 11) {
         word = "модуль";
      } else if (mod10 >= 2 && mod10 <= 4 && (mod100 < 12 || mod100 > 14)) {
         word = "модуля";
      } else {
         word = "модулей";
      }

      return n + " " + word;
   }

   private void applyCursor() {
      long handle = mc.getWindow().getHandle();
      if (arrowCursor == 0L) {
         arrowCursor = GLFW.glfwCreateStandardCursor(GLFW.GLFW_ARROW_CURSOR);
         beamCursor = GLFW.glfwCreateStandardCursor(GLFW.GLFW_IBEAM_CURSOR);
         handCursor = GLFW.glfwCreateStandardCursor(GLFW.GLFW_HAND_CURSOR);
      }

      if (this.closing) {
         GLFW.glfwSetCursor(handle, arrowCursor);
      } else if (CursorManager.shouldBeHand() || CursorManager.shouldClick()) {
         GLFW.glfwSetCursor(handle, handCursor);
      } else if (CursorManager.shouldIBeam()) {
         GLFW.glfwSetCursor(handle, beamCursor);
      } else {
         GLFW.glfwSetCursor(handle, arrowCursor);
      }
   }

   private void startClosing() {
      if (!this.closing) {
         this.closing = true;
         this.themeManager.setOpen(false);
         PlaysoundHelper.playSound("closegui.wav", 0.6, 1.0F);
         if (mc != null && mc.getWindow() != null && arrowCursor != 0L) {
            GLFW.glfwSetCursor(mc.getWindow().getHandle(), arrowCursor);
         }
      }
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (this.closing) {
         return false;
      }

      this.themeManager.mouseClicked(mouseX, mouseY, button);
      this.searchField.mouseClicked(mouseX, mouseY, button);
      if (button == 0) {
         float ix = this.winX + 6.0F;
         float iw = SIDEBAR_W - 12.0F;
         for (int i = 0; i < this.categories.size(); i++) {
            if (HoverUtil.isHovered(mouseX, mouseY, ix, this.tabY(i), iw, TAB_H)) {
               this.selectCategory(this.categories.get(i));
               return true;
            }
         }

         if (HoverUtil.isHovered(mouseX, mouseY, ix, this.bottomButtonY(1), iw, TAB_H)) {
            this.themeManager.setOpen(!this.themeManager.isOpen());
            return true;
         }

         if (HoverUtil.isHovered(mouseX, mouseY, ix, this.bottomButtonY(0), iw, TAB_H)) {
            mc.setScreen(new ConfigGuiScreen());
            return true;
         }
      }

      this.list.mouseClicked(mouseX, mouseY, button);
      return super.mouseClicked(mouseX, mouseY, button);
   }

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      if (this.closing) {
         return false;
      }

      this.themeManager.mouseReleased(mouseX, mouseY, button);
      this.list.mouseReleased(mouseX, mouseY, button);
      return super.mouseReleased(mouseX, mouseY, button);
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
      if (this.closing) {
         return false;
      }

      this.themeManager.mouseScrolled(mouseX, mouseY, horizontal, vertical);
      this.list.mouseScrolled(mouseX, mouseY, vertical);
      return super.mouseScrolled(mouseX, mouseY, horizontal, vertical);
   }

   @Override
   public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
      if (this.list.isBinding()) {
         this.list.keyPressed(keyCode, scanCode, modifiers);
         return true;
      }

      if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
         this.startClosing();
         return true;
      }

      if (this.closing) {
         return false;
      }

      this.themeManager.keyPressed(keyCode);
      this.searchField.keyPressed(keyCode, scanCode, modifiers);
      this.list.keyPressed(keyCode, scanCode, modifiers);
      return super.keyPressed(keyCode, scanCode, modifiers);
   }

   @Override
   public boolean charTyped(char chr, int modifiers) {
      if (this.closing) {
         return false;
      }

      this.themeManager.charTyped(chr);
      this.searchField.charTyped(chr, modifiers);
      this.list.charTyped(chr, modifiers);
      return super.charTyped(chr, modifiers);
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   public ApplycolorsHelper getThemeManager() {
      return this.themeManager;
   }

   public ModuleListView getList() {
      return this.list;
   }
}
