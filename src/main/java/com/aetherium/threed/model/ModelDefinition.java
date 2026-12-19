package com.aetherium.threed.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Versioned cuboid model data. Coordinates use Minecraft model pixels (16 units per block).
 * Validation is performed at construction time so malformed assets can be rejected before rendering.
 */
public record ModelDefinition(
        int formatVersion,
        String id,
        int textureWidth,
        int textureHeight,
        List<Bone> bones
) {
    public static final int CURRENT_FORMAT = 1;
    private static final Set<String> FACE_NAMES =
            Set.of("north", "south", "east", "west", "up", "down");

    public ModelDefinition {
        if (formatVersion != CURRENT_FORMAT) {
            throw new IllegalArgumentException("Unsupported model format: " + formatVersion);
        }
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Model id cannot be blank");
        }
        if (textureWidth < 1 || textureHeight < 1) {
            throw new IllegalArgumentException("Texture dimensions must be positive");
        }
        if (bones == null || bones.isEmpty()) {
            throw new IllegalArgumentException("Model needs at least one bone");
        }

        bones = List.copyOf(bones);
        Map<String, Bone> byName = new HashMap<>();
        for (Bone bone : bones) {
            if (bone == null) {
                throw new IllegalArgumentException("Model cannot contain a null bone");
            }
            if (byName.putIfAbsent(bone.name(), bone) != null) {
                throw new IllegalArgumentException("Duplicate bone: " + bone.name());
            }
        }

        for (Bone bone : bones) {
            if (bone.parent() != null && !byName.containsKey(bone.parent())) {
                throw new IllegalArgumentException("Unknown parent bone: " + bone.parent());
            }
            validateNoParentCycle(bone, byName);
            for (Cube cube : bone.cubes()) {
                validateCube(cube, textureWidth, textureHeight);
            }
        }
    }

    private static void validateNoParentCycle(Bone start, Map<String, Bone> byName) {
        Set<String> visited = new HashSet<>();
        Bone current = start;
        while (current != null) {
            if (!visited.add(current.name())) {
                throw new IllegalArgumentException("Bone hierarchy contains a cycle at: " + current.name());
            }
            current = current.parent() == null ? null : byName.get(current.parent());
        }
    }

    private static void validateCube(Cube cube, int textureWidth, int textureHeight) {
        if (cube == null) {
            throw new IllegalArgumentException("Bone cannot contain a null cube");
        }
        if (!cube.faces().keySet().equals(FACE_NAMES)) {
            throw new IllegalArgumentException("Every cuboid must define exactly north, south, east, west, up and down UV faces");
        }
        for (Map.Entry<String, FaceUv> entry : cube.faces().entrySet()) {
            FaceUv uv = entry.getValue();
            if (uv == null || uv.u() < 0 || uv.v() < 0
                    || uv.u() + uv.width() > textureWidth
                    || uv.v() + uv.height() > textureHeight) {
                throw new IllegalArgumentException("UV outside texture bounds on face: " + entry.getKey());
            }
        }
    }

    public record Bone(String name, String parent, Vec3 pivot, List<Cube> cubes) {
        public Bone {
            if (name == null || name.isBlank() || pivot == null) {
                throw new IllegalArgumentException("Bone name and pivot are required");
            }
            if (cubes == null) {
                throw new IllegalArgumentException("Bone cubes cannot be null");
            }
            cubes = List.copyOf(cubes);
        }
    }

    public record Cube(Vec3 origin, Vec3 size, Map<String, FaceUv> faces) {
        public Cube {
            if (origin == null || size == null
                    || size.x() <= 0 || size.y() <= 0 || size.z() <= 0
                    || !Double.isFinite(size.x()) || !Double.isFinite(size.y()) || !Double.isFinite(size.z())) {
                throw new IllegalArgumentException("Cube dimensions must be finite and positive");
            }
            if (faces == null) {
                throw new IllegalArgumentException("Cube faces cannot be null");
            }
            faces = Map.copyOf(faces);
        }
    }

    public record FaceUv(float u, float v, float width, float height) {
        public FaceUv {
            if (!Float.isFinite(u) || !Float.isFinite(v)
                    || !Float.isFinite(width) || !Float.isFinite(height)
                    || u < 0 || v < 0 || width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Invalid face UV");
            }
        }
    }
}
