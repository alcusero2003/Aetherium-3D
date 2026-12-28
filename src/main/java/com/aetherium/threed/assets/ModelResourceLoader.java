package com.aetherium.threed.assets;

import com.aetherium.threed.Aetherium3DClient;
import com.aetherium.threed.model.ModelDefinition;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.Reader;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

/** Loads and validates AETHERIUM cuboid model JSON during client resource reloads. */
public final class ModelResourceLoader {
    private static final Gson GSON = new GsonBuilder().create();
    private static final String PREFIX = "models/";
    private static final String SUFFIX = ".json";

    private ModelResourceLoader() {}

    public static int reload(ResourceManager manager) {
        AssetRegistry.clear();
        Map<ResourceLocation, Resource> resources = manager.listResources("models/entities",
                id -> id.getNamespace().equals("aetherium") && id.getPath().endsWith(SUFFIX));
        int loaded = 0;

        for (Map.Entry<ResourceLocation, Resource> entry : resources.entrySet()) {
            ResourceLocation resourceId = entry.getKey();
            String path = resourceId.getPath();
            if (!path.startsWith(PREFIX) || path.length() <= PREFIX.length() + SUFFIX.length()) {
                continue;
            }

            String assetPath = path.substring(PREFIX.length(), path.length() - SUFFIX.length());
            AssetId assetId;
            try {
                assetId = new AssetId(resourceId.getNamespace(), assetPath);
            } catch (IllegalArgumentException exception) {
                Aetherium3DClient.LOGGER.warn("ID de modelo inválido {}: {}", resourceId, exception.getMessage());
                continue;
            }

            try (Reader reader = entry.getValue().openAsReader()) {
                ModelDefinition model = GSON.fromJson(reader, ModelDefinition.class);
                if (model == null) throw new IllegalArgumentException("El JSON no contiene un modelo");
                AssetRegistry.register(assetId, model);
                loaded++;
            } catch (Exception exception) {
                Aetherium3DClient.LOGGER.warn("Se omitió el modelo AETHERIUM {}: {}",
                        resourceId, exception.getMessage());
            }
        }
        return loaded;
    }
}
