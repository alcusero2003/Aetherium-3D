package com.aetherium.threed.assets;

import java.util.Objects;
import java.util.regex.Pattern;

/** Stable namespaced identifier for client-side assets. */
public record AssetId(String namespace, String path) {
    private static final Pattern VALID = Pattern.compile("[a-z0-9_.-]+");
    public AssetId {
        Objects.requireNonNull(namespace, "namespace");
        Objects.requireNonNull(path, "path");
        if (!VALID.matcher(namespace).matches() || !VALID.matcher(path).matches()) {
            throw new IllegalArgumentException("Invalid asset id: " + namespace + ":" + path);
        }
    }
    @Override public String toString() { return namespace + ":" + path; }
}
