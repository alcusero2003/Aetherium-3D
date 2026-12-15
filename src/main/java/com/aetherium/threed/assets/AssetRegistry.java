package com.aetherium.threed.assets;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Lightweight duplicate-safe registry for client assets. */
public final class AssetRegistry {
    private static final Map<AssetId, Object> ASSETS = new ConcurrentHashMap<>();
    private static volatile boolean bootstrapped;

    private AssetRegistry() {}

    public static synchronized void bootstrap() {
        bootstrapped = true;
    }

    public static void clear() {
        ASSETS.clear();
    }

    public static void register(AssetId id, Object asset) {
        if (!bootstrapped) throw new IllegalStateException("AssetRegistry is not initialized");
        if (id == null || asset == null) throw new IllegalArgumentException("Asset id and value are required");
        if (ASSETS.putIfAbsent(id, asset) != null) throw new IllegalStateException("Duplicate asset: " + id);
    }

    public static Object get(AssetId id) {
        return ASSETS.get(id);
    }

    public static int size() {
        return ASSETS.size();
    }
}
