package com.aetherium.threed;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Aetherium3DClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("AETHERIUM-3D");
    @Override
    public void onInitializeClient() {
        LOGGER.info("AETHERIUM-3D client runtime initialized (foundation 0.1.0).");
    }
}
