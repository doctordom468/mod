package com.shadowmod;

import com.shadowmod.command.ShadowCommand;
import com.shadowmod.data.CapabilityEvents;
import com.shadowmod.data.ShadowCapability;
import com.shadowmod.spawn.SpawnProtectionEvents;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

@Mod(modid = ShadowMod.MODID, name = ShadowMod.NAME, version = ShadowMod.VERSION, acceptedMinecraftVersions = "[1.12.2]")
public class ShadowMod {
    public static final String MODID = "shadow";
    public static final String NAME = "Shadow";
    public static final String VERSION = "0.1.0";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        ShadowCapability.register();
        MinecraftForge.EVENT_BUS.register(new CapabilityEvents());
        MinecraftForge.EVENT_BUS.register(new SpawnProtectionEvents());
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent e) {
        e.registerServerCommand(new ShadowCommand());
    }
}
