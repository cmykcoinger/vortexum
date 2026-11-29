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



public enum ReplyType {
   NO(0),
   IGNORE(2),
   YES(1);

   public final int reply;

   private ReplyType(int var3) {
      this.reply = var3;
   }

   private static ReplyType[] getReplies() {
      ReplyType[] var10000 = new ReplyType[3];
      var10000[0] = NO;
      var10000[1] = YES;
      var10000[2] = IGNORE;
      return var10000;
   }
}
