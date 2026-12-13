# Roadmap

## 0.1.0 — base del mod cliente
- [x] Proyecto Fabric para Minecraft 1.21.4 y Java 21.
- [x] Paquetes separados para entidades, modelos, equipamiento, animaciones y efectos.
- [ ] Verificar compilación CI y artefacto JAR.

## 0.2.0 — motor de modelos y animaciones
- [ ] Formato JSON versionado para geometría cúbica, pivotes y UV por cara.
- [ ] Jerarquía de huesos e interpolación de keyframes.
- [ ] Controlador de animaciones y fallback seguro.

## 0.3.0 — entidades
- [ ] Protocolo de identificación sincronizado con Paper.
- [ ] Renderizar solo entidades AETHERIUM marcadas; no reemplazar mobs vanilla globalmente.
- [ ] Zafiriel como primera criatura completa.

## 0.4.0 — armamento y equipamiento
- [ ] Renderizado de armas, escudos y armaduras 3D.
- [ ] Transformaciones de primera y tercera persona.
- [ ] Animaciones propias de armas.

## 0.5.0 — efectos de habilidades
- [ ] Sistema ligero de partículas y mallas.
- [ ] Proyectiles, telegráficos, impactos y áreas.
- [ ] Efectos visuales solicitados por el servidor, sin autoridad de gameplay.

## 0.6.0 — integración y optimización
- [ ] Integración con sistemas Paper mediante protocolo versionado.
- [ ] Recarga y validación de assets.
- [ ] Perfilado de memoria y FPS en equipos modestos.
- [ ] Pruebas reales en cliente Minecraft 1.21.4.
