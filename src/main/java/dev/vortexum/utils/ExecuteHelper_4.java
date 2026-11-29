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


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.vortexum.Vortexum;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.command.CommandSource;

public class ExecuteHelper_4 extends ExecuteHelper_8 {
   public ExecuteHelper_4() {
      super(
         "staff"
      );
   }

   @Override
   public void execute(
      LiteralArgumentBuilder<CommandSource> val
   ) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)val.then(
                  this.literal(
                        "add"
                     )
                     .then(
                        this.arg(
                              "player",
                              StringArgumentType.word()
                           )
                           .suggests(
                              (val2, val3) -> {
                                 for (PlayerListEntry val4 : mc.getNetworkHandler()
                                    .getPlayerList()) {
                                    String name = val4.getProfile()
                                       .getName();
                                    if (name.toLowerCase()
                                       .startsWith(
                                          val3.getRemaining()
                                             .toLowerCase()
                                       )) {
                                       val3.suggest(
                                          name
                                       );
                                    }
                                 }

                                 return val3.buildFuture();
                              }
                           )
                           .executes(
                              val5 -> {
                                 String name2 = (String)val5.getArgument(
                                    "player",
                                    String.class
                                 );
                                 if (!Vortexum.INSTANCE
                                    .staffStorage
                                    .isStaff(
                                       name2
                                    )) {
                                    Vortexum.INSTANCE
                                       .staffStorage
                                       .add(
                                          name2
                                       );
                                    ChatUtil.sendMessage(
                                       "Игрок "
                                          + name2
                                          + " добавлен в список стаффов!"
                                    );
                                 } else {
                                    ChatUtil.sendMessage(
                                       "Игрок "
                                          + name2
                                          + " уже в списке стаффов!"
                                    );
                                 }

                                 return 1;
                              }
                           )
                     )
               ))
               .then(
                  this.literal(
                        "remove"
                     )
                     .then(
                        this.arg(
                              "player",
                              StringArgumentType.word()
                           )
                           .suggests(
                              (val6, val7) -> {
                                 Vortexum.INSTANCE
                                    .staffStorage
                                    .getStaffs()
                                    .stream()
                                    .sorted(String::compareTo)
                                    .filter(
                                       val8 -> val8.startsWith(
                                             val7.getRemaining()
                                          )
                                    )
                                    .forEach(
                                       val7::suggest
                                    );
                                 return val7.buildFuture();
                              }
                           )
                           .executes(
                              val9 -> {
                                 String name3 = (String)val9.getArgument(
                                    "player",
                                    String.class
                                 );
                                 if (Vortexum.INSTANCE
                                    .staffStorage
                                    .isStaff(
                                       name3
                                    )) {
                                    Vortexum.INSTANCE
                                       .staffStorage
                                       .remove(
                                          name3
                                       );
                                    ChatUtil.sendMessage(
                                       "Игрок "
                                          + name3
                                          + " удалён из списка стаффов!"
                                    );
                                 } else {
                                    ChatUtil.sendMessage(
                                       "Игрок "
                                          + name3
                                          + " не найден в списке стаффов!"
                                    );
                                 }

                                 return 1;
                              }
                           )
                     )
               ))
            .then(
               this.literal(
                     "list"
                  )
                  .executes(
                     val10 -> {
                        StringBuilder val11 = new StringBuilder();
                        if (Vortexum.INSTANCE.staffStorage.getStaffs().isEmpty()) {
                           ChatUtil.sendMessage(
                              "Список стаффов пуст!"
                           );
                        } else {
                           for (int i = 0;
                              i
                                 < Vortexum.INSTANCE.staffStorage.getStaffs().size();
                              i++
                           ) {
                              val11.append(
                                 Vortexum.INSTANCE
                                    .staffStorage
                                    .getStaffs()
                                    .get(
                                       i
                                    )
                              );
                              if (i
                                 < Vortexum.INSTANCE.staffStorage.getStaffs().size() - 1) {
                                 val11.append(
                                    ", "
                                 );
                              }
                           }

                           val11.append(
                              "."
                           );
                           ChatUtil.sendMessage(
                              "Стаффы: "
                                 + val11
                           );
                        }

                        return 1;
                     }
                  )
            ))
         .then(
            this.literal(
                  "clear"
               )
               .executes(
                  val12 -> {
                     if (!Vortexum.INSTANCE.staffStorage.isEmpty()) {
                        Vortexum.INSTANCE.staffStorage.clear();
                        ChatUtil.sendMessage(
                           "Список стаффов очищен!"
                        );
                     } else {
                        ChatUtil.sendMessage(
                           "Список стаффов пуст!"
                        );
                     }

                     return 1;
                  }
               )
         );
   }
}
