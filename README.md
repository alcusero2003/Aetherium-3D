# AETHERIUM-3D

Mod cliente Fabric para los recursos visuales 3D de AETHERIUM: entidades, armamento, equipamiento, efectos de habilidades y animaciones.

## Plataforma objetivo
- Minecraft 1.21.4
- Fabric Loader
- Java 21
- Servidor compatible: Paper 1.21.4 (la lógica de juego permanece en el servidor)

## Estado
**0.1.0 — base inicial del mod cliente.** Esta primera etapa establece el proyecto Fabric, los paquetes de runtime y los contratos de datos. Todavía no incluye renderizadores finales ni assets 3D terminados.

## Principios
- El servidor es autoritativo para IA, daño, habilidades, inventario y resultados.
- El cliente se ocupa de la presentación: modelos, texturas, animaciones y partículas.
- Modelos cúbicos/pixel-art compatibles con la estética Minecraft.
- Runtime propio y ligero; GeckoLib no es dependencia obligatoria.
- No sustituir renderizadores vanilla globales: los cambios deben aplicarse solo a entidades AETHERIUM identificadas.
- Carga segura: si un asset falla, usar fallback y registrar el error sin bloquear el inicio.

## Módulos previstos
- Entity renderer y modelos.
- Equipment renderer para armas y armaduras.
- Animation runtime.
- Skill FX runtime.
- Asset manager y validadores.

Consulta [docs/ROADMAP.md](docs/ROADMAP.md) y [docs/ASSET_FORMATS.md](docs/ASSET_FORMATS.md).
