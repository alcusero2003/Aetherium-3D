package com.aetherium.threed.model;
public record Vec3(float x, float y, float z) {
 public static final Vec3 ZERO=new Vec3(0,0,0), ONE=new Vec3(1,1,1);
 public Vec3 { if(!Float.isFinite(x)||!Float.isFinite(y)||!Float.isFinite(z)) throw new IllegalArgumentException("Vector components must be finite"); }
 public static Vec3 lerp(Vec3 a,Vec3 b,float d){float t=Math.max(0,Math.min(1,d));return new Vec3(a.x+(b.x-a.x)*t,a.y+(b.y-a.y)*t,a.z+(b.z-a.z)*t);}
}
