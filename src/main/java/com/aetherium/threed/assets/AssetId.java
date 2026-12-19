package com.aetherium.threed.assets;
import java.util.Objects;
import java.util.regex.Pattern;
/** Stable namespaced identifier for assets and nested resource paths. */
public record AssetId(String namespace,String path){
 private static final Pattern NS=Pattern.compile("[a-z0-9_.-]+"), PATH=Pattern.compile("[a-z0-9/._-]+");
 public AssetId {Objects.requireNonNull(namespace);Objects.requireNonNull(path);if(!NS.matcher(namespace).matches()||!PATH.matcher(path).matches()||path.startsWith("/")||path.endsWith("/")||path.contains(".."))throw new IllegalArgumentException("Invalid asset id: "+namespace+":"+path);}
 @Override public String toString(){return namespace+":"+path;}
}
