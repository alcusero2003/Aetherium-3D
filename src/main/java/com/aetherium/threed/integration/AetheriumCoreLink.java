package com.aetherium.threed.integration;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.util.List;

/** Optional CORE module registration. The 3D asset runtime remains standalone. */
public final class AetheriumCoreLink {
    private static final Logger LOGGER = LoggerFactory.getLogger("AETHERIUM-3D");
    private static Object module;
    private static Class<?> moduleApi, coreClientApi;
    private static boolean connected;
    private AetheriumCoreLink() {}

    public static void connect() {
        if (!FabricLoader.getInstance().isModLoaded("aetherium")) {
            LOGGER.info("AETHERIUM-CORE absent; AETHERIUM-3D runs independently.");
            return;
        }
        try {
            Object coreEntry = FabricLoader.getInstance().getEntrypoints("client", Object.class).stream()
                    .filter(entry -> entry.getClass().getName().equals("io.aetherium.core.fabric.AetheriumFabricClient"))
                    .findFirst().orElseThrow(() -> new IllegalStateException("CORE client entrypoint unavailable"));
            ClassLoader loader = coreEntry.getClass().getClassLoader();
            moduleApi = Class.forName("io.aetherium.api.AetheriumModule", true, loader);
            Class<?> descriptorApi = Class.forName("io.aetherium.api.ModuleDescriptor", true, loader);
            Class<?> platformApi = Class.forName("io.aetherium.api.ModulePlatform", true, loader);
            @SuppressWarnings({"rawtypes", "unchecked"})
            Object fabric = Enum.valueOf((Class<? extends Enum>) platformApi.asSubclass(Enum.class), "FABRIC");
            String version = FabricLoader.getInstance().getModContainer("aetherium_3d")
                    .orElseThrow().getMetadata().getVersion().getFriendlyString();
            Constructor<?> constructor = descriptorApi.getConstructor(
                    String.class, String.class, platformApi, String.class, List.class);
            Object descriptor = constructor.newInstance("aetherium:threed", version, fabric, "^0.4.0", List.of());
            InvocationHandler handler = (proxy, method, args) -> switch (method.getName()) {
                case "descriptor" -> descriptor;
                case "onEnable", "onDisable" -> null;
                case "toString" -> "AETHERIUM module aetherium:threed";
                case "hashCode" -> System.identityHashCode(proxy);
                case "equals" -> proxy == (args == null ? null : args[0]);
                default -> throw new UnsupportedOperationException(method.getName());
            };
            module = Proxy.newProxyInstance(loader, new Class<?>[]{moduleApi}, handler);
            coreClientApi = Class.forName("io.aetherium.core.fabric.AetheriumFabricClient", true, loader);
            coreClientApi.getMethod("registerModule", moduleApi).invoke(null, module);
            connected = true;
            LOGGER.info("Registered AETHERIUM-3D with CORE as aetherium:threed.");
            ClientLifecycleEvents.CLIENT_STOPPING.register(client -> disconnect());
        } catch (ReflectiveOperationException | LinkageError | RuntimeException failure) {
            LOGGER.warn("Could not register AETHERIUM-3D with CORE; continuing standalone.", rootCause(failure));
            disconnect();
        }
    }

    private static Throwable rootCause(Throwable error) {
        Throwable current = error;
        while (current.getCause() != null) current = current.getCause();
        return current;
    }

    private static void disconnect() {
        if (!connected || module == null || coreClientApi == null) return;
        try { coreClientApi.getMethod("unregisterModule", moduleApi).invoke(null, module); }
        catch (ReflectiveOperationException | RuntimeException failure) {
            LOGGER.warn("Could not unregister AETHERIUM-3D from CORE.", rootCause(failure));
        } finally { connected = false; module = null; moduleApi = null; coreClientApi = null; }
    }
}
