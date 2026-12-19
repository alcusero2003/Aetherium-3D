package com.aetherium.threed.animation;
import com.aetherium.threed.model.Vec3;
import java.util.List;
/** Bone animation clip. Rotations use degrees; translation and scale are model-local. */
public record AnimationClip(String id,int durationTicks,boolean looping,List<Keyframe> keyframes){
 public AnimationClip {if(id==null||id.isBlank())throw new IllegalArgumentException("Animation id cannot be blank");if(durationTicks<1)throw new IllegalArgumentException("Duration must be positive");keyframes=List.copyOf(keyframes);for(Keyframe f:keyframes)if(f.tick()>durationTicks)throw new IllegalArgumentException("Keyframe exceeds clip duration");}
 public record Keyframe(int tick,String bone,Vec3 translation,Vec3 rotation,Vec3 scale){
  public Keyframe {if(tick<0||bone==null||bone.isBlank()||translation==null||rotation==null||scale==null)throw new IllegalArgumentException("Invalid animation keyframe");}
 }
 public record BoneTransform(Vec3 translation,Vec3 rotation,Vec3 scale){public static final BoneTransform IDENTITY=new BoneTransform(Vec3.ZERO,Vec3.ZERO,Vec3.ONE);}
}
