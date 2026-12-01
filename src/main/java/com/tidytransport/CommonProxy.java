package com.tidytransport;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;

public class CommonProxy {

    // Read config, create and register blocks, items and tile entities.
    public void preInit(FMLPreInitializationEvent event) {
        Config.synchronizeConfiguration(event.getSuggestedConfigurationFile());
        TidyTransport.LOG.info("{} loading, version {}", TidyTransport.NAME, Tags.VERSION);
    }

    // Register recipes and network packets.
    public void init(FMLInitializationEvent event) {}

    // Set up integration with other mods.
    public void postInit(FMLPostInitializationEvent event) {}

    // Register server commands.
    public void serverStarting(FMLServerStartingEvent event) {}
}
