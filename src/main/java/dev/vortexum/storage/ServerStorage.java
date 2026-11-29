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


import dev.vortexum.api.events.EventInvoker;
import dev.vortexum.api.events.EventLink;
import dev.vortexum.api.events.implement.EventPacket;
import dev.vortexum.api.events.implement.EventPopTotem;
import dev.vortexum.api.events.implement.EventTickPre;
import java.lang.reflect.InvocationTargetException;
import lombok.Generated;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;

public class ServerStorage implements IMinecraft {
   private int serverSlot;
   private float serverYaw;
   private float serverPitch;
   private float fallDistance;
   private double serverX;
   private double serverY;
   private double serverZ;
   private boolean serverOnGround;
   private boolean serverSprinting;
   private boolean serverSneaking;
   private boolean serverHorizontalCollision;

   public ServerStorage() {
      EventInvoker.register(this);
   }

   @EventLink
   public void onTick(
      EventTickPre event
   ) {
      if (mc.player != null && mc.world != null) {
         double dist = mc.player
               .prevY
            - mc.player.getY();
         if (mc.player.isOnGround()) {
            this.fallDistance = 0.0F;
         } else if (dist
            > 0.0) {
            this.fallDistance += (float)dist;
         }
      }
   }

   @EventLink
   public void onPacketSend(
      EventPacket event
   ) {
      if (mc.player != null && mc.world != null) {
         if (event.getPacket() instanceof PlayerMoveC2SPacket val
            )
          {
            if (val.changesPosition()
               )
             {
               this.serverX = val.getX(
                  mc.player.getX()
               );
               this.serverY = val.getY(
                  mc.player.getY()
               );
               this.serverZ = val.getZ(
                  mc.player.getZ()
               );
            }

            if (val.changesLook()
               )
             {
               this.serverYaw = val.getYaw(
                  mc.player.getYaw()
               );
               this.serverPitch = val.getPitch(
                  mc.player.getPitch()
               );
            }

            this.serverOnGround = val.isOnGround();
            this.serverHorizontalCollision = val.horizontalCollision();
         }

         if (event.getPacket() instanceof UpdateSelectedSlotC2SPacket val2
            )
          {
            this.serverSlot = val2.getSelectedSlot();
         }

         if (event.getPacket() instanceof ClientCommandC2SPacket val3
            )
          {
            switch (val3.getMode()) {
               case START_SPRINTING:
                  if (this.serverSprinting) {
                     event.cancel();
                  }

                  this.serverSprinting = true;
                  break;
               case STOP_SPRINTING:
                  if (!this.serverSprinting) {
                     event.cancel();
                  }

                  this.serverSprinting = false;
                  break;
               case PRESS_SHIFT_KEY:
                  this.serverSneaking = true;
                  break;
               case RELEASE_SHIFT_KEY:
                  this.serverSneaking = false;
            }
         }
      }
   }

   @EventLink
   public void onPacketReceive(
      EventPacket event
   ) throws InvocationTargetException, IllegalAccessException, InstantiationException {
      if (mc.player != null && mc.world != null) {
         if (event.getPacket() instanceof EntityStatusS2CPacket val
            && val.getStatus()
               == 35) {
            if (!(
               val.getEntity(
                  mc.world
               ) instanceof PlayerEntity player2
            )) {
               return;
            }

            EventInvoker.invoke(
               new EventPopTotem(
                  player2
               )
            );
         }
      }
   }

   @Generated
   public int getServerSlot() {
      return this.serverSlot;
   }

   @Generated
   public float getServerYaw() {
      return this.serverYaw;
   }

   @Generated
   public float getServerPitch() {
      return this.serverPitch;
   }

   @Generated
   public float getFallDistance() {
      return this.fallDistance;
   }

   @Generated
   public double getServerX() {
      return this.serverX;
   }

   @Generated
   public double getServerY() {
      return this.serverY;
   }

   @Generated
   public double getServerZ() {
      return this.serverZ;
   }

   @Generated
   public boolean isServerOnGround() {
      return this.serverOnGround;
   }

   @Generated
   public boolean isServerSprinting() {
      return this.serverSprinting;
   }

   @Generated
   public boolean isServerSneaking() {
      return this.serverSneaking;
   }

   @Generated
   public boolean isServerHorizontalCollision() {
      return this.serverHorizontalCollision;
   }
}
