package com.aetherium.threed.animation;
import com.aetherium.threed.animation.AnimationClip.*;
import com.aetherium.threed.model.Vec3;
import java.util.*;
/** Stateless per-bone keyframe sampler with linear interpolation and loop seam blending. */
public final class AnimationPoseEvaluator {
 private AnimationPoseEvaluator(){}
 public static Map<String,BoneTransform> sample(AnimationClip clip,float tick){
  if(!Float.isFinite(tick))throw new IllegalArgumentException("Animation time must be finite");
  float time=clip.looping()?((tick%clip.durationTicks())+clip.durationTicks())%clip.durationTicks():Math.max(0,Math.min(clip.durationTicks(),tick));
  Map<String,List<Keyframe>> groups=new HashMap<>();
  for(Keyframe f:clip.keyframes())groups.computeIfAbsent(f.bone(),k->new ArrayList<>()).add(f);
  Map<String,BoneTransform> pose=new HashMap<>();
  groups.forEach((bone,frames)->{frames.sort(Comparator.comparingInt(Keyframe::tick));pose.put(bone,sampleBone(frames,time,clip.looping(),clip.durationTicks()));});
  return Map.copyOf(pose);
 }
 private static BoneTransform sampleBone(List<Keyframe> fs,float t,boolean loop,int duration){
  if(fs.size()==1)return pose(fs.get(0));
  Keyframe left=null,right=null;
  for(Keyframe f:fs){if(f.tick()<=t)left=f;if(f.tick()>=t){right=f;break;}}
  if(left==null){if(!loop)return pose(fs.get(0));left=fs.get(fs.size()-1);right=fs.get(0);float span=duration-left.tick()+right.tick();return blend(left,right,span<=0?0:(duration-left.tick()+t)/span);}
  if(right==null){if(!loop)return pose(fs.get(fs.size()-1));left=fs.get(fs.size()-1);right=fs.get(0);float span=duration-left.tick()+right.tick();return blend(left,right,span<=0?0:(t-left.tick())/span);}
  if(left.tick()==right.tick())return pose(left);
  return blend(left,right,(t-left.tick())/(right.tick()-left.tick()));
 }
 private static BoneTransform pose(Keyframe f){return new BoneTransform(f.translation(),f.rotation(),f.scale());}
 private static BoneTransform blend(Keyframe a,Keyframe b,float d){return new BoneTransform(Vec3.lerp(a.translation(),b.translation(),d),Vec3.lerp(a.rotation(),b.rotation(),d),Vec3.lerp(a.scale(),b.scale(),d));}
}
