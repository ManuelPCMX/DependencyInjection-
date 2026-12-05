# Bitácora del flujo agéntico · Patrón Dependency Injection

Registro de cada ejecución del flujo `/construir-caso-de-uso`. El orquestador
agrega una fila al terminar.

> **Nota:** este caso de uso lo construyó Claude Code en una sesión de trabajo
> directa, siguiendo las mismas fases del flujo (análisis → desarrollo →
> pruebas → documentación → revisión), no mediante el comando. Las correcciones
> registradas abajo son las que realmente se hicieron. Las siguientes
> ejecuciones del comando agregarán sus propias filas.

| Fecha | Versión | Caso de uso | Vueltas desarrollo ↔ pruebas | Vueltas de revisión | Pruebas | Resultado |
|---|---|---|---|---|---|---|
| 04/12/2026 | 1 · reservas | Registrar y confirmar una reserva de cancha | — | — | 5 / 5 | ❌ Reemplazado (no seguía la temática del proyecto) |
| 04/12/2026 | 2 · RPG | Duelo en el reino (dado inyectado) | 1 (mensajes de la demostración) | 1 (diagramas UML) | 13 / 13 | ✅ Aprobado por la revisión automática |

## Observaciones
- **Versión 1**: usaba un sistema de reservas de canchas con un `Notificador`
  (correo / SMS). El equipo pidió rehacerlo para que siguiera el mismo proyecto
  que los demás patrones (el RPG «Reino de Patrones») y la misma estructura de
  carpetas (`codigo-fuente/`, `pruebas/`, `scripts/`, `docs/`, `.claude/`).
- **Versión 2 · análisis**: se eligió el combate con dados porque tiene una
  necesidad real de dos implementaciones: azar en el modo normal y un guion fijo
  en el modo tutorial (y en las pruebas).
- **Versión 2 · desarrollo**: en el primer borrador `DadoCargado` reutilizaba un
  método de validación de `DadoAleatorio`, lo que acoplaba entre sí a las dos
  implementaciones. Se corrigió dándole a cada una su propia validación.
- **Versión 2 · pruebas de la demostración**: al ejecutar un solo modo
  (`ejecutar.ps1 tutorial`) la salida decía «resolvió los dos duelos», y con un
  modo inválido se imprimía el título antes del error. Se corrigió: la
  composición se hace antes de imprimir y la frase solo aparece con dos modos.
- **Versión 2 · diagramas**: se corrigió una flecha «create» que atravesaba la
  caja del consumidor y una etiqueta del diagrama de secuencia que parecía un
  retorno del `Combatiente`.
- **Total actual**: 13 pruebas, 0 fallidas; compilación con `-Xlint:all` sin avisos.
