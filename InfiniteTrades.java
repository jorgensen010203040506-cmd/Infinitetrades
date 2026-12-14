package com.infinitetrades;

import net.minecraftforge.common.MinecraftForge;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;

@Mod(modid = InfiniteTrades.MODID, version = Tags.VERSION, name = "Infinite Trades", acceptedMinecraftVersions = "[1.7.10]")
public class InfiniteTrades {

    public static final String MODID = "infinitetrades";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new VillagerHandler());
    }
}
