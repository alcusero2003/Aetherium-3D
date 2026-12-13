package com.aetherium.threed.skills;

/** Visual-only skill effect; gameplay outcomes are controlled by the server. */
public record SkillFxDefinition(String id, String effectType, int durationTicks, float scale) {
    public SkillFxDefinition {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Effect id cannot be blank");
        if (effectType == null || effectType.isBlank()) throw new IllegalArgumentException("Effect type cannot be blank");
        if (durationTicks < 1) throw new IllegalArgumentException("Duration must be positive");
        if (!Float.isFinite(scale) || scale <= 0) throw new IllegalArgumentException("Scale must be positive and finite");
    }
}
