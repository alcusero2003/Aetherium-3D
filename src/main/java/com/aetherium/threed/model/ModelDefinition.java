package com.aetherium.threed.model;
import java.util.*;
/** Versioned cuboid model data. Coordinates use Minecraft model pixels (16 units per block). */
public record ModelDefinition(int formatVersion,String id,int textureWidth,int textureHeight,List<Bone> bones){
 public static final int CURRENT_FORMAT=1;
 public ModelDefinition {
  if(formatVersion!=CURRENT_FORMAT) throw new IllegalArgumentException("Unsupported model format: "+formatVersion);
  if(id==null||id.isBlank()) throw new IllegalArgumentException("Model id cannot be blank");
  if(textureWidth<1||textureHeight<1) throw new IllegalArgumentException("Texture dimensions must be positive");
  bones=List.copyOf(bones); if(bones.isEmpty()) throw new IllegalArgumentException("Model needs at least one bone");
  Set<String> names=new HashSet<>();
  for(Bone b:bones) if(!names.add(b.name())) throw new IllegalArgumentException("Duplicate bone: "+b.name());
  for(Bone b:bones) if(b.parent()!=null&&!names.contains(b.parent())) throw new IllegalArgumentException("Unknown parent bone: "+b.parent());
  for(Bone b:bones) if(b.name().equals(b.parent())) throw new IllegalArgumentException("Bone cannot parent itself: "+b.name());
 }
 public record Bone(String name,String parent,Vec3 pivot,List<Cube> cubes){
  public Bone {if(name==null||name.isBlank()||pivot==null)throw new IllegalArgumentException("Bone name and pivot are required");cubes=List.copyOf(cubes);}
 }
 public record Cube(Vec3 origin,Vec3 size,Map<String,FaceUv> faces){
  public Cube {if(origin==null||size==null||size.x()<=0||size.y()<=0||size.z()<=0)throw new IllegalArgumentException("Cube dimensions must be positive");faces=Map.copyOf(faces);if(faces.isEmpty())throw new IllegalArgumentException("Cube needs face UVs");}
 }
 public record FaceUv(float u,float v,float width,float height){
  public FaceUv {if(!Float.isFinite(u)||!Float.isFinite(v)||!Float.isFinite(width)||!Float.isFinite(height)||width<=0||height<=0)throw new IllegalArgumentException("Invalid face UV");}
 }
}
