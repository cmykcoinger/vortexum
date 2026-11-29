package dev.vortexum.core;
import dev.vortexum.animation.*;
import dev.vortexum.clickgui.*;
import dev.vortexum.discord.*;
import dev.vortexum.hud.*;
import dev.vortexum.protection.*;
import dev.vortexum.render.*;
import dev.vortexum.rotation.*;
import dev.vortexum.settings.*;
import dev.vortexum.storage.*;
import dev.vortexum.utils.*;


import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;

public interface IMinecraft {
   public MinecraftClient mc = MinecraftClient.getInstance();
   public Window mw = mc.getWindow();
}
