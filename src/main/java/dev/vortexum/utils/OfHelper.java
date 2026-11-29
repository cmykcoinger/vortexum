package dev.vortexum.utils;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.core.*;
import dev.vortexum.core.Module;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;


import java.util.List;
import lombok.Generated;

public class OfHelper {
   protected final GetrgbHelper topLeftColor;
   protected final GetrgbHelper bottomLeftColor;
   protected final GetrgbHelper topRightColor;
   protected final GetrgbHelper bottomRightColor;

   protected OfHelper(
      GetrgbHelper val,
      GetrgbHelper val2,
      GetrgbHelper val3,
      GetrgbHelper val4
   ) {
      this.topLeftColor = val;
      this.bottomLeftColor = val2;
      this.topRightColor = val3;
      this.bottomRightColor = val4;
   }

   public static OfHelper of(
      GetrgbHelper val,
      GetrgbHelper val2,
      GetrgbHelper val3,
      GetrgbHelper val4
   ) {
      return new OfHelper(
         val,
         val2,
         val3,
         val4
      );
   }

   public static OfHelper of(
      List<GetrgbHelper> list
   ) {
      return new OfHelper(
         list.get(
            0
         ),
         list.get(
            1
         ),
         list.get(
            2
         ),
         list.get(
            3
         )
      );
   }

   public OfHelper rotate() {
      return this;
   }

   public OfHelper mulAlpha(
      float f
   ) {
      return new OfHelper(
         this.topLeftColor
            .mulAlpha(
               f
            ),
         this.bottomLeftColor
            .mulAlpha(
               f
            ),
         this.topRightColor
            .mulAlpha(
               f
            ),
         this.bottomRightColor
            .mulAlpha(
               f
            )
      );
   }

   @Generated
   public GetrgbHelper getTopLeftColor() {
      return this.topLeftColor;
   }

   @Generated
   public GetrgbHelper getBottomLeftColor() {
      return this.bottomLeftColor;
   }

   @Generated
   public GetrgbHelper getTopRightColor() {
      return this.topRightColor;
   }

   @Generated
   public GetrgbHelper getBottomRightColor() {
      return this.bottomRightColor;
   }
}
