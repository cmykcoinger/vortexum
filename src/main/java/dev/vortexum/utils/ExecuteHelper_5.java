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


import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.vortexum.Vortexum;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.command.CommandSource;

public class ExecuteHelper_5 extends ExecuteHelper_8 {
   public ExecuteHelper_5() {
      super("kpk");
   }

   @Override
   public void execute(
      LiteralArgumentBuilder<CommandSource> val
   ) {
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)val.then(
         this.arg(
               "X",
               IntegerArgumentType.integer()
            )
            .then(
               this.arg("Z", IntegerArgumentType.integer())
                  .executes(
                     val2 -> {
                        int x = (Integer)val2.getArgument(
                           "X", Integer.class
                        );
                        int x2 = (Integer)val2.getArgument(
                           "Z", Integer.class
                        );
                        GetxHelper val3 = new GetxHelper(
                           (double)x,
                           (double)x2
                        );
                        Vortexum.INSTANCE
                           .waypointStorage
                           .set(
                              val3
                           );
                        String var4 = "Метка поставлена: ";
                        Object[] var10001 = new Object[2];
                        var10001[0] = x;
                        var10001[1] = x2;
                        ChatUtil.sendMessage(I18n.translate(var4, var10001));
                        return 1;
                     }
                  )
            )
      );
      var10000.then(
         this.literal("remove")
            .executes(
               val4 -> {
                  if (!Vortexum.INSTANCE.waypointStorage.isEmpty()) {
                     Vortexum.INSTANCE.waypointStorage.clear();
                     ChatUtil.sendMessage(I18n.translate("Метка удалена!", new Object[0]));
                  } else {
                     ChatUtil.sendMessage(I18n.translate("Метки не было", new Object[0]));
                  }

                  return 1;
               }
            )
      );
   }
}
