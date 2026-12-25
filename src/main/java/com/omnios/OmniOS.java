package com.omnios;

import com.omnios.block.ModBlocks;
import com.omnios.event.BlockInteractions;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class OmniOS implements ModInitializer {
    public static final String MOD_ID = "omnios";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        BlockInteractions.initialize();
        LOGGER.info("OmniOS 0.4.0 initialized");
    }
}
