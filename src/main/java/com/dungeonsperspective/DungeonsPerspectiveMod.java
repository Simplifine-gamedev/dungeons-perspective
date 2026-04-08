package com.dungeonsperspective;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DungeonsPerspectiveMod implements ModInitializer {
    public static final String MOD_ID = "dungeons-perspective";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Dungeons Perspective mod initialized!");
    }
}
