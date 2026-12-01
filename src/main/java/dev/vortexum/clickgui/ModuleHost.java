package dev.vortexum.clickgui;

import dev.vortexum.animation.Animation;

/**
 * Контейнер, внутри которого рисуются {@link ModuleComponent}: старые колонки
 * ({@link ClampscrollHelper}) или новое окно ({@link ModuleListView}).
 */
public interface ModuleHost {
   /** Общая прозрачность контейнера (0..1), её читают модуль и его настройки. */
   Animation getAnimationAlpha();

   /** Верхняя граница видимой области, по ней обрезаются раскрытые настройки. */
   float getClipTop();

   /** Нижняя граница видимой области. */
   float getClipBottom();

   /** Менеджер тем, который открывает кнопка в модуле Interface. */
   ApplycolorsHelper getThemeManager();
}
