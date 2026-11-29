package dev.vortexum.storage;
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
import dev.vortexum.utils.*;


import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class FriendStorage {
   private final List<String> friends = new ArrayList<>();

   public void add(
      String str
   ) {
      if (!str.isEmpty()
         )
       {
         this.friends
            .add(
               str
            );
      }
   }

   public void remove(
      String str
   ) {
      this.friends
         .remove(
            str
         );
   }

   public void clear() {
      this.friends.clear();
   }

   public boolean isFriend(
      String str
   ) {
      return this.friends
         .contains(
            str
         );
   }

   public boolean isEmpty() {
      return this.friends.isEmpty();
   }

   @Generated
   public List<String> getFriends() {
      return this.friends;
   }
}
