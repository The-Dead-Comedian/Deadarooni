package com.dead_comedian.deadarooni;

import com.dead_comedian.deadarooni.registries.DeadarooniDamageTypes;
import com.dead_comedian.deadarooni.registries.DeadarooniEffects;
import com.dead_comedian.deadarooni.registries.DeadarooniItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Deadarooni.MOD_ID)
public class Deadarooni {
    public static final String MOD_ID = "deadarooni";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Deadarooni(IEventBus modEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);

        DeadarooniItems.register(modEventBus);
        DeadarooniEffects.register(modEventBus);
        }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM COMMON SETUP");
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
    }
}
