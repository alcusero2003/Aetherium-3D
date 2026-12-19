# AETHERIUM-3D

Mod cliente Fabric para recursos visuales 3D de AETHERIUM: entidades, armas, equipamiento, efectos y animaciones.

## Plataforma
- Minecraft 1.21.4 · Fabric · Java 21
- Servidor Paper 1.21.4; la lógica de juego permanece en el servidor.

## Estado
**0.2.1 — carga y validación de modelos JSON.** El cliente ahora descubre los modelos de `assets/aetherium/models/entities/` durante la recarga de recursos, los valida (jerarquía, ciclos, seis caras UV y límites de textura) y los registra de forma segura. El renderer conectado a entidades del juego sigue pendiente.

## Principios
- Paper es autoritativo para IA, daño, habilidades, inventario y resultados.
- Fabric se ocupa de modelos, texturas, animaciones y partículas.
- Geometría cúbica/pixel-art compatible con Minecraft.
- Runtime propio y ligero; GeckoLib no es dependencia obligatoria.
- No sustituir renderizadores vanilla globales.
- Assets inválidos deben usar fallback y no bloquear el inicio.

Consulta docs/ROADMAP.md y docs/ASSET_FORMATS.md.
