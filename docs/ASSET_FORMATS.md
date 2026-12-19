# Formatos de recursos — AETHERIUM-3D 0.2.0

## Modelo JSON (formatVersion 1)
Ruta: assets/<namespace>/models/entities/<nombre>.json. Coordenadas en píxeles de modelo Minecraft (16 unidades por bloque).

La raíz contiene formatVersion, id, textureWidth, textureHeight y bones. Cada hueso define name, parent (null para la raíz), pivot y cubes. Cada cubo define origin, size y faces con UV independientes para north, south, east, west, up y down; cada UV contiene u, v, width y height.

El validador rechaza versiones desconocidas, dimensiones no positivas, valores no finitos, huesos duplicados y referencias a padres inexistentes. El renderer deberá usar fallback seguro ante assets inválidos.

## Animaciones
Cada clip contiene id, durationTicks, looping y keyframes. Cada keyframe identifica tick, bone, translation, rotation (grados) y scale. El evaluador interpola linealmente por hueso y cruza el último/primer keyframe en clips cíclicos.

## Rutas
- assets/aetherium/models/entities/
- assets/aetherium/models/equipment/
- assets/aetherium/textures/entities/
- assets/aetherium/textures/equipment/
- assets/aetherium/animations/
- assets/aetherium/skill_fx/

GeckoLib no es obligatorio. Paper conserva autoridad sobre IA, daño, habilidades e inventario.
