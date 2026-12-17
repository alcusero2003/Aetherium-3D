# Contratos visuales 3D — AETHERIUM 0.2.0

## Alcance
Mod Fabric 1.21.4 / Java 21 para modelos cúbicos, renderizado de entidades AETHERIUM, armas/equipamiento, animaciones y efectos de habilidades. No contiene autoridad de juego.

## Integración con los módulos nuevos
- **AETHERIUM-DIVINIDADES-**: avatares, proyecciones, auras, manifestaciones parciales y efectos de Caída Divina/retorno. La esencia protegida nunca se representa como borrada o muerta definitivamente.
- **AETHERIUM-PORTALES-DEL-MUNDO-**: campo dimensional visible, anillos de convergencia, distorsión de tránsito y efectos de llegada.
- **AETHERIUM-GRIETAS**: apertura/cierre de Grietas, telegráficos de jefes, impactos y recompensas visuales.
- **AETHERIUM-CIVILIZATIONS**: vestimentas por cultura/especie, insignias, estandartes, caravanas, guardias, diplomáticos y variantes de edificios.
- **AETHERIUM-CHARACTERS**: animaciones físicas y visuales de habilidades activas, sin calcular daño localmente.
- **AETHERIUM-WORLDS**: agua Celestial, lava Dracónica, lámparas y efectos ambientales existentes.

## Formato de assets
- Modelos y animaciones ligeros, con fallback vanilla si falta un recurso.
- Texturas pixel-art compatibles con Minecraft.
- Identificadores namespaced y manifiesto por asset.
- Animaciones por estados discretos (idle, walk, attack, cast, stagger, recover), no bucles costosos.
- Efectos de habilidades deben tener presupuesto de partículas configurable y distancia máxima.
- No exigir GeckoLib. Usar runtime propio salvo que una necesidad concreta justifique una dependencia.

## Seguridad y rendimiento
El servidor envía estado validado y el cliente solo lo representa. Nunca inferir un golpe, curación, recompensa, muerte, cambio de fase o éxito de habilidad desde una animación local.
