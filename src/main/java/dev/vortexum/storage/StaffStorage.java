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

public class StaffStorage {
   private final List<String> staffs = new ArrayList<>();

   public void add(
      String str
   ) {
      if (!str.isEmpty()
         )
       {
         this.staffs
            .add(
               str
            );
      }
   }

   public void remove(
      String str
   ) {
      this.staffs
         .remove(
            str
         );
   }

   public void clear() {
      this.staffs.clear();
   }

   public boolean isStaff(
      String str
   ) {
      return this.staffs
         .contains(
            str
         );
   }

   public boolean isEmpty() {
      return this.staffs.isEmpty();
   }

   @Generated
   public List<String> getStaffs() {
      return this.staffs;
   }
}
