# 📐 Diagramas UML · Patrón Dependency Injection

Diagramas necesarios para entender el caso de uso **Duelo en el reino**. Están en
formato **SVG** (vectorial). Se entregan **únicamente en SVG** dentro de `docs/uml/`.

| Archivo | Qué muestra |
|---|---|
| [diagrama-clases.svg](uml/diagrama-clases.svg) | Clases, su **rol en el patrón** (abstracción, implementaciones, consumidor, inyector), atributos, métodos y relaciones |
| [diagrama-secuencia.svg](uml/diagrama-secuencia.svg) | El **flujo** del caso de uso: la raíz de composición crea el dado, lo inyecta y luego se libra el duelo |

## Notación usada
| Símbolo | Significado |
|---|---|
| `«interface»`, `«consumidor»`, `«inyector»`… | Estereotipo: tipo de elemento o rol en el patrón |
| `+` / `−` | Público / privado |
| Texto subrayado | Miembro `static` |
| Línea punteada con triángulo hueco ┄▷ | Realización (`implements`) |
| Línea continua con flecha abierta ──> | Asociación (el consumidor guarda la interfaz en un campo) |
| Línea punteada con flecha abierta ┄> | Dependencia («usa», «create») |
| Flecha con punta rellena → (secuencia) | Llamada a un método |
| Flecha punteada ┄> (secuencia) | Retorno o creación («create») |
| Marco `loop […]` | Pasos que se repiten mientras se cumple la condición |
| Círculos numerados | Orden de los pasos del flujo |

## Diagrama de clases
![Diagrama de clases](uml/diagrama-clases.svg)

## Diagrama de secuencia
![Diagrama de secuencia](uml/diagrama-secuencia.svg)
