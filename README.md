# AETHERIUM-3D

Mod cliente Fabric para recursos visuales 3D de AETHERIUM: entidades, armas, equipamiento, efectos y animaciones.

## Plataforma
- Minecraft 1.21.4 · Fabric · Java 21
- Servidor Paper 1.21.4; la lógica de juego permanece en el servidor.

## Estado
**0.2.0 — formato de modelos cúbicos y evaluador de animaciones.** Incluye validación de jerarquías, UV por cara, keyframes de traslación/rotación/escala e interpolación por hueso. Todavía no incluye renderer final ni carga JSON conectada al juego.

## Principios
- Paper es autoritativo para IA, daño, habilidades, inventario y resultados.
- Fabric se ocupa de modelos, texturas, animaciones y partículas.
- Geometría cúbica/pixel-art compatible con Minecraft.
- Runtime propio y ligero; GeckoLib no es dependencia obligatoria.
- No sustituir renderizadores vanilla globales.
- Assets inválidos deben usar fallback y no bloquear el inicio.

Consulta docs/ROADMAP.md y docs/ASSET_FORMATS.md.
