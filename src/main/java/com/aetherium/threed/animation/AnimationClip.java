package com.aetherium.threed.animation;

import java.util.List;

/** Data contract for bone-based animation clips. */
public record AnimationClip(String id, int durationTicks, boolean looping, List<Keyframe> keyframes) {
    public AnimationClip {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Animation id cannot be blank");
        if (durationTicks < 1) throw new IllegalArgumentException("Duration must be positive");
        keyframes = List.copyOf(keyframes);
    }
    public record Keyframe(int tick, String bone, float x, float y, float z) {
        public Keyframe {
            if (tick < 0) throw new IllegalArgumentException("Tick cannot be negative");
            if (bone == null || bone.isBlank()) throw new IllegalArgumentException("Bone cannot be blank");
        }
    }
}
