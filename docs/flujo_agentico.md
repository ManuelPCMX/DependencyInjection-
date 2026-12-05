# 🤖 Flujo agéntico · Patrón Dependency Injection

Este documento describe el **flujo de trabajo asistido por IA** con el que se
construyó el caso de uso **Duelo en el reino** del patrón Dependency Injection
en el videojuego de rol «Reino de Patrones». También explica qué parte valida
el equipo.

![Diagrama del flujo agéntico](flujo_agentico/diagrama-flujo-agentico.png)

---

## 1. Objetivo

Construir, con apoyo de agentes de IA y bajo supervisión del equipo, un caso de
uso en Java del patrón **Dependency Injection** que:

- Haga que un servicio dependa de una **abstracción** (`Dado`) y reciba la
  implementación **desde fuera, por su constructor**.
- Mantenga la **composición de objetos fuera del consumidor** (en
  `RaizDeComposicion`) y demuestre el **mismo caso de uso con dos
  implementaciones intercambiables**.
- Quede **probado, documentado** (README, UML en SVG, infografía) y **revisado**
  contra los criterios de aceptación de la tarea.

## 2. Entradas

| Entrada | Descripción |
|---|---|
| Enunciado de la tarea | Caso de uso, criterios de aceptación de Dependency Injection y lista de entregables obligatorios. |
| Patrón y temática | Patrón **Dependency Injection** · temática **videojuego de rol (RPG)** (argumento del comando: `rpg`). |
| Proyectos anteriores | Los repositorios de Singleton, Factory Method, Abstract Factory, Builder y Prototype del mismo RPG: estructura, estilo visual y agentes. |
| Reglas del proyecto | [`CLAUDE.md`](../CLAUDE.md): todo en español, Javadoc, reglas del patrón, rutas de cada entregable y definición de «terminado». |
| Plantilla de especificación | [`flujo_agentico/plantillas/especificacion-caso-de-uso.md`](flujo_agentico/plantillas/especificacion-caso-de-uso.md) |
| Definición de los agentes | [`.claude/agents/`](../.claude/agents/) y el orquestador [`.claude/commands/construir-caso-de-uso.md`](../.claude/commands/construir-caso-de-uso.md) |

## 3. Pasos

| # | Etapa | Responsable | Entrada | Salida | Si falla… |
|---|---|---|---|---|---|
| 1 | Análisis | agente `analista-de-patrones` | patrón + temática | especificación del caso de uso | — |
| 2 | Desarrollo | agente `desarrollador-java` | especificación | código en `codigo-fuente/` | — |
| 3 | Pruebas | agente `probador-java` | código | pruebas + informe | vuelve al paso 2 (máx. 3 veces) |
| 4 | Documentación | agente `documentador-tecnico` | código aprobado | UML (SVG), infografía, documentos, README | — |
| 5 | Revisión automática | agente `revisor-de-calidad` | todo lo anterior | APROBADO / cambios | vuelve al agente responsable (máx. 2 veces) |
| 6 | **Validación humana** | **equipo** | todos los entregables | aprobación final y commit | se pide la corrección y se repite el paso correspondiente |

Para ejecutar el flujo, abre la carpeta del proyecto en VS Code con la extensión
**Claude Code** (o en la terminal con `claude`) y escribe:

```text
/construir-caso-de-uso rpg
```

## 4. Agentes y herramientas utilizadas

| Agente / herramienta | Archivo | Uso |
|---|---|---|
| 🧭 Orquestador | [`.claude/commands/construir-caso-de-uso.md`](../.claude/commands/construir-caso-de-uso.md) | Comando `/construir-caso-de-uso`: coordina a los agentes en orden |
| 🔍 Analista | [`.claude/agents/analista-de-patrones.md`](../.claude/agents/analista-de-patrones.md) | Diseña el caso de uso, las clases y las pruebas |
| 👨‍💻 Desarrollador | [`.claude/agents/desarrollador-java.md`](../.claude/agents/desarrollador-java.md) | Escribe el código Java comentado en español |
| 🧪 Probador | [`.claude/agents/probador-java.md`](../.claude/agents/probador-java.md) | Escribe y ejecuta las pruebas |
| 📝 Documentador | [`.claude/agents/documentador-tecnico.md`](../.claude/agents/documentador-tecnico.md) | Diagramas UML en SVG, infografía y documentos |
| ✅ Revisor | [`.claude/agents/revisor-de-calidad.md`](../.claude/agents/revisor-de-calidad.md) | Verifica la lista de control de la tarea |
| Claude Code (modelo Claude) | — | Asistente de IA que ejecuta los agentes |
| JDK 17+ (`javac`, `java`) | [`scripts/`](../scripts/) | Compilar (`-Xlint:all`), ejecutar la demo y correr las pruebas |
| Microsoft Edge / Chrome sin ventana | [`scripts/generar-imagenes.ps1`](../scripts/generar-imagenes.ps1) | Exportar la infografía SVG a PNG y revisar visualmente los diagramas |
| Git y GitHub | — | Control de versiones y entrega del repositorio |

## 5. Archivos generados

| Tipo | Archivos |
|---|---|
| Especificación | [`docs/flujo_agentico/especificaciones/inyeccion-de-dependencias.md`](flujo_agentico/especificaciones/inyeccion-de-dependencias.md) |
| Código Java | [`Dado.java`](../codigo-fuente/src/rpg/patrones/inyeccion/Dado.java), [`DadoAleatorio.java`](../codigo-fuente/src/rpg/patrones/inyeccion/DadoAleatorio.java), [`DadoCargado.java`](../codigo-fuente/src/rpg/patrones/inyeccion/DadoCargado.java), [`ServicioDeCombate.java`](../codigo-fuente/src/rpg/patrones/inyeccion/ServicioDeCombate.java), [`RaizDeComposicion.java`](../codigo-fuente/src/rpg/patrones/inyeccion/RaizDeComposicion.java), [`Combatiente.java`](../codigo-fuente/src/rpg/patrones/inyeccion/Combatiente.java), [`ResultadoDeAtaque.java`](../codigo-fuente/src/rpg/patrones/inyeccion/ResultadoDeAtaque.java), [`DemostracionInyeccion.java`](../codigo-fuente/src/rpg/patrones/inyeccion/DemostracionInyeccion.java), [`Principal.java`](../codigo-fuente/src/rpg/Principal.java), [`Consola.java`](../codigo-fuente/src/rpg/utilidades/Consola.java) |
| Pruebas | [`pruebas/src/rpg/pruebas/`](../pruebas/src/rpg/pruebas/) (`PruebasInyeccion`, `DadoEspia`, `Verificador`, `EjecutorDePruebas`) |
| UML (solo SVG) | [`docs/uml/diagrama-clases.svg`](uml/diagrama-clases.svg), [`docs/uml/diagrama-secuencia.svg`](uml/diagrama-secuencia.svg) |
| Infografía | [`docs/infografia_patron.png`](infografia_patron.png) (fuente editable: [`docs/fuentes/infografia_patron.svg`](fuentes/infografia_patron.svg)) |
| Documentación | [`README.md`](../README.md), [`docs/inyeccion-de-dependencias.md`](inyeccion-de-dependencias.md), [`docs/guia-de-ejecucion.md`](guia-de-ejecucion.md), [`docs/pruebas.md`](pruebas.md), [`docs/diagramas-uml.md`](diagramas-uml.md) |
| Registro | [`docs/flujo_agentico/bitacora.md`](flujo_agentico/bitacora.md) |
| Scripts | [`scripts/`](../scripts/) (compilar, ejecutar, probar, generar imágenes) |

## 6. Validación humana

La IA propone y el **equipo decide**. Todo lo que generan los agentes se trata
como un borrador hasta que una persona lo revisa.

**Validaciones ya realizadas**

| Qué se validó | Cómo se validó | Resultado |
|---|---|---|
| Elección del caso de uso | El equipo revisó la primera versión (reservas de canchas con notificador) y **pidió rehacerla** con la temática del RPG «Reino de Patrones», igual que los demás patrones (ver [bitácora](flujo_agentico/bitacora.md)). | ✅ Cambiado a «Duelo en el reino» |
| Estructura del repositorio | Se comparó con los repositorios de los otros patrones (Prototype como referencia) y se adoptó la misma organización de carpetas y documentos. | ✅ Igual que los demás |

**Lista de control del equipo antes de entregar** (marcar al revisar)

- [ ] Leer `ServicioDeCombate.java` y confirmar que solo usa la interfaz `Dado` y que no hay ningún `new DadoAleatorio` / `new DadoCargado` fuera de `RaizDeComposicion`.
- [ ] Ejecutar `scripts/ejecutar.ps1` y comprobar que el mismo duelo funciona con los dos dados.
- [ ] Ejecutar `scripts/probar.ps1`: 13 pruebas superadas, 0 fallidas, sin avisos de compilación.
- [ ] Comparar los nombres de clases y métodos de los SVG de `docs/uml/` con el código.
- [ ] Revisar y ajustar la infografía (definición, funcionamiento, cuándo usarlo, ventajas y limitaciones).
- [ ] Revisar que el README explica cómo la inyección reduce el acoplamiento y facilita sustituir dependencias.

> **Criterio del equipo:** solo se hace commit después de compilar, ejecutar,
> probar y leer el resultado.
