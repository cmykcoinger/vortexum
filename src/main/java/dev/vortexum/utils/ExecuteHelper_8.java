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


import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import lombok.Generated;
import net.minecraft.command.CommandSource;

public abstract class ExecuteHelper_8 implements IMinecraft {
   private final String command;

   public ExecuteHelper_8(
      String str
   ) {
      this.command = str;
   }

   public abstract void execute(LiteralArgumentBuilder<CommandSource> var1);

   public void register(
      CommandDispatcher<CommandSource> val
   ) {
      LiteralArgumentBuilder val2 = LiteralArgumentBuilder.literal(
         this.command
      );
      this.execute(
         val2
      );
      val.register(
         val2
      );
   }

   protected <T> RequiredArgumentBuilder<CommandSource, T> arg(
      String str,
      ArgumentType<T> val
   ) {
      return RequiredArgumentBuilder.argument(
         str,
         val
      );
   }

   protected LiteralArgumentBuilder<CommandSource> literal(
      String str
   ) {
      return LiteralArgumentBuilder.literal(
         str
      );
   }

   @Generated
   public String getCommand() {
      return this.command;
   }
}
