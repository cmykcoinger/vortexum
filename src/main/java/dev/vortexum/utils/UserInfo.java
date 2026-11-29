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



public class UserInfo {
   private final String username;
   private final int uid;
   private final String role;
   private final String expireDate;

   public UserInfo(
      String str,
      int n,
      String str2,
      String str3
   ) {
      this.username = str;
      this.uid = n;
      this.role = str2;
      this.expireDate = str3;
   }

   public static UserInfo empty() {
      return new UserInfo("Unknown", 0, "Unknown", "");
   }

   public String getUsername() {
      return this.username;
   }

   public int getUid() {
      return this.uid;
   }

   public String getRole() {
      return this.role;
   }

   public String getExpireDate() {
      return this.expireDate;
   }
}
