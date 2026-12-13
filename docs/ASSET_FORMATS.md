# Formatos de recursos

Los recursos usarán IDs con namespace, por ejemplo `aetherium:zafiriel`.

Rutas previstas:
- `assets/aetherium/models/entities/`
- `assets/aetherium/models/equipment/`
- `assets/aetherium/textures/entities/`
- `assets/aetherium/textures/equipment/`
- `assets/aetherium/animations/`
- `assets/aetherium/skill_fx/`

Los modelos describirán geometría cúbica, pivotes, huesos, dimensiones de textura y UV por cara. Las animaciones describirán clips, duración, repetición y keyframes por hueso. Los efectos describirán emisores visuales, duración, escala y parámetros de material.

Reglas: Minecraft 1.21.4/Fabric/Java 21; GeckoLib no será obligatorio; los modelos y texturas propios no dependerán de un resource pack; assets inválidos tendrán fallback seguro. El servidor seguirá siendo autoritativo para daño y resultados de habilidades.
