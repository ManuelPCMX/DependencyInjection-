# Reglas del proyecto «Reino de Patrones — Dependency Injection»

Este archivo lo lee Claude Code automáticamente. Define las convenciones que
**todos los agentes** del flujo agéntico deben respetar.

## Objetivo
Caso de uso en Java que pone en práctica el patrón **Dependency Injection**
(Inyección de Dependencias) dentro de la temática de un **videojuego de rol
(RPG)** original llamado «Reino de Patrones».

Caso de uso actual: **Duelo en el reino** (resolver un duelo con tiradas de dado).

## Convenciones obligatorias
1. **Todo en español**: nombres de clases, métodos, variables, comentarios,
   mensajes de consola y documentación. Se permiten el nombre en inglés del
   patrón (Dependency Injection) y las palabras clave de Java.
2. **Identificadores sin tildes ni ñ** (por ejemplo `obtenerDanio`) para evitar
   problemas de codificación. Los textos (`String`) y comentarios sí llevan tildes.
3. **Cada clase y cada método público lleva Javadoc** explicando qué hace y qué
   rol cumple en el patrón.
4. **Código del patrón** en `codigo-fuente/src/rpg/patrones/inyeccion/`, con la
   clase `DemostracionInyeccion` que ejecuta el caso de uso paso a paso desde `rpg.Principal`.
5. **Reglas del patrón**:
   - El consumidor (`ServicioDeCombate`) recibe su dependencia **por constructor**
     y solo conoce la **interfaz** (`Dado`). Nunca hace `new` de una clase
     concreta ni la busca (sin *Service Locator*, `Class.forName` ni fábricas internas).
   - La composición de objetos ocurre **solo** en `RaizDeComposicion`.
   - El mismo caso de uso se demuestra con **dos implementaciones intercambiables**
     (`DadoAleatorio` y `DadoCargado`).
6. **Pruebas sin dependencias externas** en `pruebas/src/rpg/pruebas/`
   (`PruebasInyeccion`, registrada en `EjecutorDePruebas`; doble de prueba `DadoEspia`).
7. **Documentación del patrón**:
   - Diagramas UML: `docs/uml/diagrama-clases.svg` y `docs/uml/diagrama-secuencia.svg` (**solo SVG**).
   - Infografía: `docs/infografia_patron.png` (fuente: `docs/fuentes/infografia_patron.svg`).
   - Documento: `docs/inyeccion-de-dependencias.md` y flujo agéntico: `docs/flujo_agentico.md`.
   - Especificación: `docs/flujo_agentico/especificaciones/inyeccion-de-dependencias.md`.
8. Las imágenes se escriben en **SVG**; solo la infografía y el diagrama del flujo se exportan a PNG con
   `scripts/generar-imagenes.ps1`.

## Comandos
| Acción | Windows (PowerShell) | Linux / macOS / Git Bash |
|---|---|---|
| Compilar | `.\scripts\compilar.ps1` | `./scripts/compilar.sh` |
| Ejecutar | `.\scripts\ejecutar.ps1 [tutorial\|normal]` | `./scripts/ejecutar.sh [tutorial\|normal]` |
| Probar | `.\scripts\probar.ps1` | `./scripts/probar.sh` |
| Imágenes PNG | `.\scripts\generar-imagenes.ps1` | — |

## Definición de «terminado»
- `probar` termina con **0 pruebas fallidas** y el compilador no muestra avisos.
- La demostración se ejecuta sin errores y muestra el mismo duelo con los dos dados.
- Existen el código, las pruebas, los diagramas, la infografía, la documentación
  y la especificación del patrón, y el `README.md` está actualizado.
