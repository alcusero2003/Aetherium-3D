package com.aetherium.threed;

import com.aetherium.threed.integration.AetheriumCoreLink;

import com.aetherium.threed.assets.AssetRegistry;
import com.aetherium.threed.assets.ModelResourceLoader;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Aetherium3DClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("AETHERIUM-3D");

    @Override
    public void onInitializeClient() {
        AssetRegistry.bootstrap();
        ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(
                new SimpleSynchronousResourceReloadListener() {
                    @Override
                    public ResourceLocation getFabricId() {
                        return ResourceLocation.fromNamespaceAndPath("aetherium_3d", "model_assets");
                    }

                    @Override
                    public void reload(ResourceManager manager) {
                        int loaded = ModelResourceLoader.reload(manager);
                        LOGGER.info("AETHERIUM-3D cargó {} modelos cúbicos.", loaded);
                    }
                });
        AetheriumCoreLink.connect();
        LOGGER.info("AETHERIUM-3D client runtime initialized (0.2.1).");
    }
}
