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


import java.awt.Color;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public final class ChatUtil {
   public static void sendMessage(
      Object val
   ) {
      MinecraftClient val2 = MinecraftClient.getInstance();
      if (val2.player
         == null) {
         System.out
            .println(
               "Vortexum "
                  + val
            );
      } else {
         MutableText text = Text.literal(
            ""
         );
         String text2 = "Vortexum";

         for (int i = 0;
            i
               < text2.length();
            i++
         ) {
            text.append(
               Text.literal(
                     String.valueOf(
                        text2.charAt(
                           i
                        )
                     )
                  )
                  .setStyle(
                     Style.EMPTY
                        .withBold(true)
                        .withColor(
                           TextColor.fromRgb(
                              ColorUtil.gradient(
                                 ColorUtil.getThemeColor(0),
                                 ColorUtil.getThemeColor(90),
                                 (float)i
                                    / (float)text2.length()
                              )
                           )
                        )
                  )
            );
         }

         text.append(
            Text.literal(" -> ")
               .setStyle(
                  Style.EMPTY
                     .withBold(false)
                     .withColor(
                        TextColor.fromRgb(
                           new Color(
                                 200,
                                 200,
                                 200
                              )
                              .getRGB()
                        )
                     )
               )
         );
         text.append(
            Text.literal(
                  String.valueOf(
                     val
                  )
               )
               .setStyle(
                  Style.EMPTY
                     .withBold(false)
                     .withColor(
                        TextColor.fromRgb(
                           new Color(
                                 200,
                                 200,
                                 200
                              )
                              .getRGB()
                        )
                     )
               )
         );
         val2.player
            .sendMessage(
               text,
               false
            );
      }
   }

   @Generated
   private ChatUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
