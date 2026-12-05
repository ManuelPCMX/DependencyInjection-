# 💉 Patrón Dependency Injection · Reino de Patrones

### Inyección de dependencias — Duelo en el reino

> Proyecto de **Ingeniería de Software** que implementa en Java el patrón
> **Dependency Injection** (Inyección de Dependencias) mediante un caso de uso
> de **«Reino de Patrones»**, un videojuego de rol (RPG) original. El servicio
> de combate depende de una **abstracción** (`Dado`) y recibe la
> implementación **desde fuera, por su constructor**. El mismo duelo se juega
> con un dado aleatorio (modo normal) y con un dado cargado (modo tutorial).
> El trabajo se hizo con un **flujo agéntico** de 5 agentes de IA y con
> validación humana del equipo.

☕ Java 17+ (probado con OpenJDK 26) · 🧪 13 pruebas, 0 fallidas · 📐 2 diagramas UML (SVG) · 🖼️ 1 infografía · 🤖 5 agentes · 🇪🇸 100 % en español

![Infografía del patrón Dependency Injection](docs/infografia_patron.png)

---

## 📑 Contenido
1. [Problema y caso de uso](#-problema-y-caso-de-uso)
2. [Patrón aplicado](#-patrón-aplicado)
3. [Cómo la inyección reduce el acoplamiento](#-cómo-la-inyección-reduce-el-acoplamiento-y-facilita-sustituir-dependencias)
4. [Estructura de carpetas](#-estructura-de-carpetas)
5. [Requisitos](#-requisitos)
6. [Instrucciones para ejecutar](#-instrucciones-para-ejecutar)
7. [Diagramas UML](#-diagramas-uml)
8. [Pruebas](#-pruebas)
9. [Flujo agéntico](#-flujo-agéntico)
10. [Documentación](#-documentación)
11. [Cumplimiento de la tarea](#-cumplimiento-de-la-tarea)
12. [Tecnologías y referencias](#️-tecnologías-y-referencias)

---

## 🎮 Problema y caso de uso

| | |
|---|---|
| **Problema** | En cada ataque el juego tira un d20. Si el servicio de combate **creara su propio dado** (`new DadoAleatorio()`), quedaría atado al azar: no se podría ofrecer un **modo tutorial** con un combate guionizado, ni **probar** las reglas con resultados predecibles, sin modificar y recompilar el servicio. |
| **Caso de uso** | **Resolver un duelo con tiradas de dado.** Sir Arturo, caballero del rey, se enfrenta a un Goblin. Se atacan por turnos: se tira un d20, se suma el bono de ataque y, si el total alcanza la defensa del rival, el ataque acierta (20 = crítico con daño doble, 1 = pifia). El duelo termina cuando uno cae. |
| **Actor** | El jugador, que elige el modo de juego (representado por la clase cliente `DemostracionInyeccion`). |
| **Variantes** | **Modo normal**: dado aleatorio. **Modo tutorial**: dado cargado que sigue un guion fijo (crítico, fallo, pifia, acierto y golpe final) para enseñar las reglas. |

---

## 💡 Patrón aplicado

> La **Inyección de Dependencias** hace que un objeto **reciba desde fuera**
> las dependencias que necesita, en lugar de crearlas o buscarlas él mismo.
> El objeto depende de una **interfaz**, y una **raíz de composición** decide
> qué implementación concreta entregarle.

| Rol del patrón | Clase | Archivo |
|---|---|---|
| **Abstracción** (interfaz) | `Dado` con `lanzar(caras)` y `describir()` | [Dado.java](codigo-fuente/src/rpg/patrones/inyeccion/Dado.java) |
| **Implementación #1** | `DadoAleatorio` (modo normal; semilla opcional) | [DadoAleatorio.java](codigo-fuente/src/rpg/patrones/inyeccion/DadoAleatorio.java) |
| **Implementación #2** | `DadoCargado` (modo tutorial; guion fijo) | [DadoCargado.java](codigo-fuente/src/rpg/patrones/inyeccion/DadoCargado.java) |
| **Consumidor** | `ServicioDeCombate` (recibe el `Dado` por constructor) | [ServicioDeCombate.java](codigo-fuente/src/rpg/patrones/inyeccion/ServicioDeCombate.java) |
| **Inyector / raíz de composición** | `RaizDeComposicion` (único lugar con `new` de los dados) | [RaizDeComposicion.java](codigo-fuente/src/rpg/patrones/inyeccion/RaizDeComposicion.java) |
| **Cliente** | `DemostracionInyeccion` (ejecuta el caso de uso con ambos dados) | [DemostracionInyeccion.java](codigo-fuente/src/rpg/patrones/inyeccion/DemostracionInyeccion.java) |
| Entidades del juego | `Combatiente` y `ResultadoDeAtaque` | [Combatiente.java](codigo-fuente/src/rpg/patrones/inyeccion/Combatiente.java), [ResultadoDeAtaque.java](codigo-fuente/src/rpg/patrones/inyeccion/ResultadoDeAtaque.java) |
| Doble de prueba | `DadoEspia` (3.ª implementación, solo en pruebas) | [DadoEspia.java](pruebas/src/rpg/pruebas/DadoEspia.java) |

**Inyección por constructor (en el consumidor):**
```java
public final class ServicioDeCombate {
    private final Dado dado;                       // solo la ABSTRACCIÓN

    public ServicioDeCombate(Dado dado) {          // la dependencia llega desde fuera
        this.dado = Objects.requireNonNull(dado, "Se debe inyectar un Dado en el ServicioDeCombate.");
    }

    public ResultadoDeAtaque atacar(Combatiente atacante, Combatiente defensor) {
        int tirada = dado.lanzar(CARAS_DEL_DADO);  // no sabe (ni le importa) qué dado es
        ...
    }
}
```

**Composición fuera del consumidor (en la raíz de composición):**
```java
public static ServicioDeCombate crearCombateModoTutorial() {
    Dado dado = new DadoCargado(GUION_TUTORIAL);   // implementación #2
    return new ServicioDeCombate(dado);            // 💉 se inyecta
}

public static ServicioDeCombate crearCombateModoNormal(long semilla) {
    Dado dado = new DadoAleatorio(semilla);        // implementación #1
    return new ServicioDeCombate(dado);            // 💉 se inyecta
}
```

**El mismo caso de uso con las dos implementaciones** (en `DemostracionInyeccion`):
```java
ejecutarCasoDeUso(1, "modo tutorial", RaizDeComposicion.crearCombateModoTutorial());
ejecutarCasoDeUso(2, "modo normal",   RaizDeComposicion.crearCombateModoNormal(7));
// dentro: servicio.librarDuelo(heroe, goblin);  ← idéntico para los dos dados
```

`ServicioDeCombate` **no** hace `new DadoAleatorio()` ni `new DadoCargado(...)`,
no usa un *Service Locator*, ni `Class.forName`, ni una fábrica interna. Solo
importa la interfaz `Dado`.

---

## 🔗 Cómo la inyección reduce el acoplamiento y facilita sustituir dependencias

| Sin inyección (acoplado) | Con inyección (desacoplado) |
|---|---|
| `private final Dado dado = new DadoAleatorio();` dentro del servicio | `public ServicioDeCombate(Dado dado)` |
| El servicio conoce la clase concreta | El servicio solo conoce la interfaz `Dado` |
| Para el modo tutorial hay que **editar el servicio** (un `if`, otra clase…) | Se inyecta un `DadoCargado` desde la raíz de composición |
| Las pruebas dependen del azar | Las pruebas inyectan un `DadoEspia` predecible |

1. **Se depende de una abstracción, no de un detalle.** `ServicioDeCombate`
   solo conoce la interfaz `Dado`. No sabe que existen `DadoAleatorio` ni
   `DadoCargado`, así que cambiar cómo se generan las tiradas **no le afecta**.
   Es el Principio de Inversión de Dependencias (la «D» de SOLID).
2. **El consumidor deja de decidir qué crear.** La decisión de *qué* dado usar
   se mueve a la `RaizDeComposicion`, que es el único lugar del programa que
   conoce las clases concretas. Cambiar de modo es cambiar **una línea** allí, o
   un argumento al ejecutar (`tutorial` / `normal`).
3. **Abierto a extensión, cerrado a modificación.** Para agregar, por ejemplo,
   un `DadoConVentaja` (tira dos veces y se queda con el mayor), basta con
   escribir `class DadoConVentaja implements Dado` e inyectarlo. `ServicioDeCombate`
   no se modifica ni hay que volver a probarlo.
4. **Pruebas aisladas.** Las pruebas inyectan `DadoEspia`, que siempre devuelve
   el mismo número y cuenta cuántas veces se lanzó. Así se comprueban las reglas
   (acierto, crítico, pifia) sin azar y sin tocar el código de producción.
5. **Dependencias explícitas.** Como la dependencia está en el constructor,
   quien lee la clase ve de inmediato qué necesita. El objeto nunca queda en un
   estado inválido, porque el constructor rechaza `null` y el campo es `final`.

La demostración lo **comprueba en ejecución**: con reflexión imprime que el
único campo de `ServicioDeCombate` es `dado : Dado (interfaz)` y que su
constructor es `ServicioDeCombate(Dado)`. Además, la primera prueba automática
falla si alguien agrega un campo o un parámetro de una clase concreta.

---

## 📁 Estructura de carpetas

```text
📦 DependencyInjection/
│
├── 📘 README.md                          ← este documento
├── 📏 CLAUDE.md                          ← reglas comunes para los agentes de IA
├── 🙈 .gitignore / .gitattributes
│
├── 🤖 .claude/                           ← implementación del flujo agéntico
│   ├── agents/                           ← los 5 agentes especializados
│   │   ├── analista-de-patrones.md
│   │   ├── desarrollador-java.md
│   │   ├── probador-java.md
│   │   ├── documentador-tecnico.md
│   │   └── revisor-de-calidad.md
│   └── commands/
│       └── construir-caso-de-uso.md      ← orquestador: /construir-caso-de-uso
│
├── ☕ codigo-fuente/                      ← CÓDIGO JAVA
│   └── src/rpg/
│       ├── Principal.java                ← punto de entrada (main)
│       ├── utilidades/
│       │   └── Consola.java              ← formato de la salida por consola
│       └── patrones/inyeccion/           ← CLASES DEL PATRÓN
│           ├── Dado.java                 ← «Abstracción» (interfaz)
│           ├── DadoAleatorio.java        ← «Implementación #1» (modo normal)
│           ├── DadoCargado.java          ← «Implementación #2» (modo tutorial)
│           ├── ServicioDeCombate.java    ← «Consumidor» (inyección por constructor)
│           ├── RaizDeComposicion.java    ← «Inyector» (raíz de composición)
│           ├── Combatiente.java          ← entidad del juego
│           ├── ResultadoDeAtaque.java    ← resultado de cada ataque (record)
│           └── DemostracionInyeccion.java ← «Cliente»: ejecuta el caso de uso
│
├── 🧪 pruebas/                           ← PRUEBAS AUTOMÁTICAS
│   └── src/rpg/pruebas/
│       ├── Verificador.java              ← mini marco de pruebas (sin dependencias)
│       ├── DadoEspia.java                ← doble de prueba (3.ª implementación)
│       ├── PruebasInyeccion.java         ← 13 pruebas del patrón
│       └── EjecutorDePruebas.java        ← ejecuta las pruebas
│
├── 📚 docs/                              ← DOCUMENTACIÓN Y ENTREGABLES
│   ├── flujo_agentico.md                 ← flujo de trabajo asistido (entregable 4)
│   ├── infografia_patron.png             ← infografía del patrón (entregable 6)
│   ├── uml/                              ← diagramas UML, solo SVG (entregable 5)
│   │   ├── diagrama-clases.svg
│   │   └── diagrama-secuencia.svg
│   ├── README.md                         ← índice de la documentación
│   ├── inyeccion-de-dependencias.md      ← el patrón explicado a fondo
│   ├── diagramas-uml.md                  ← notación de los diagramas
│   ├── guia-de-ejecucion.md              ← requisitos y solución de problemas
│   ├── pruebas.md                        ← estrategia y resultados
│   ├── fuentes/
│   │   └── infografia_patron.svg         ← fuente editable de la infografía
│   └── flujo_agentico/                   ← material de apoyo del flujo agéntico
│       ├── bitacora.md                   ← registro de ejecuciones y correcciones
│       ├── diagrama-flujo-agentico.svg / .png
│       ├── especificaciones/inyeccion-de-dependencias.md
│       └── plantillas/especificacion-caso-de-uso.md
│
└── ⚙️ scripts/                            ← AUTOMATIZACIÓN
    ├── compilar.ps1 / compilar.sh
    ├── ejecutar.ps1 / ejecutar.sh        ← acepta: tutorial | normal
    ├── probar.ps1   / probar.sh
    └── generar-imagenes.ps1              ← exporta la infografía SVG a PNG
```

> La carpeta `bin/` se crea al compilar y no se sube al repositorio.

---

## 🧰 Requisitos

- **JDK 17 o superior** (se usan `record` y `switch` con flechas). Probado con OpenJDK 26.
  `java -version` y `javac -version` deben funcionar.
- No se necesita Maven, Gradle, ninguna librería externa ni conexión a internet.
- Opcional: PowerShell (Windows) o Bash (Linux, macOS o Git Bash) para los scripts.

---

## 🚀 Instrucciones para ejecutar

Desde la carpeta raíz del proyecto:

**Windows (PowerShell)**
```powershell
.\scripts\ejecutar.ps1            # compila y ejecuta el caso de uso con los dos dados
.\scripts\ejecutar.ps1 tutorial   # solo con DadoCargado
.\scripts\ejecutar.ps1 normal     # solo con DadoAleatorio
.\scripts\probar.ps1              # compila y ejecuta las pruebas
```

**Linux / macOS / Git Bash**
```bash
./scripts/ejecutar.sh             # o: ./scripts/ejecutar.sh tutorial | normal
./scripts/probar.sh
```

**Manual (sin scripts)**
```bash
javac -encoding UTF-8 -d bin/app $(find codigo-fuente/src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp bin/app rpg.Principal
```

Si PowerShell bloquea los scripts: `powershell -ExecutionPolicy Bypass -File .\scripts\ejecutar.ps1`.
Más detalles en la [guía de ejecución](docs/guia-de-ejecucion.md).

### Salida del programa

El **mismo caso de uso** (`librarDuelo`) se ejecuta con las **dos
implementaciones** inyectadas. Al final, la sección «Verificación» comprueba
con reflexión que el consumidor solo depende de la interfaz.

```text
======================================================================
  PATRÓN DEPENDENCY INJECTION  -  DUELO EN EL REINO
======================================================================

  Composición de objetos (fuera del consumidor)
----------------------------------------------------------------------
   * RaizDeComposicion crea el Dado concreto y lo inyecta por el constructor de ServicioDeCombate.
   * ServicioDeCombate solo conoce la interfaz Dado: no hace «new» ni busca la clase concreta.

  Implementación inyectada #1 (modo tutorial): DadoCargado (guion [20, 4, 1, 14, 9])
----------------------------------------------------------------------
   * En combate: Sir Arturo (30/30 PV)  vs  Goblin (18/18 PV)
   [1] Sir Arturo ataca a Goblin: d20=20 (total 25) -> ¡CRÍTICO! 16 de daño  [Goblin: 2 PV]
   [2] Goblin ataca a Sir Arturo: d20=4 (total 7) -> falla  [Sir Arturo: 30 PV]
   [3] Sir Arturo ataca a Goblin: d20=1 (total 6) -> ¡pifia! falla automáticamente  [Goblin: 2 PV]
   [4] Goblin ataca a Sir Arturo: d20=14 (total 17) -> acierta, 6 de daño  [Sir Arturo: 24 PV]
   [5] Sir Arturo ataca a Goblin: d20=9 (total 14) -> acierta, 8 de daño  [Goblin: 0 PV]
   * Ganador: Sir Arturo (24/30 PV) en 5 ataques.

  Implementación inyectada #2 (modo normal): DadoAleatorio (azar, semilla 7)
----------------------------------------------------------------------
   * En combate: Sir Arturo (30/30 PV)  vs  Goblin (18/18 PV)
   [1] Sir Arturo ataca a Goblin: d20=17 (total 22) -> acierta, 8 de daño  [Goblin: 10 PV]
   [2] Goblin ataca a Sir Arturo: d20=5 (total 8) -> falla  [Sir Arturo: 30 PV]
   [3] Sir Arturo ataca a Goblin: d20=6 (total 11) -> falla  [Goblin: 10 PV]
   [4] Goblin ataca a Sir Arturo: d20=5 (total 8) -> falla  [Sir Arturo: 30 PV]
   [5] Sir Arturo ataca a Goblin: d20=1 (total 6) -> ¡pifia! falla automáticamente  [Goblin: 10 PV]
   [6] Goblin ataca a Sir Arturo: d20=15 (total 18) -> acierta, 6 de daño  [Sir Arturo: 24 PV]
   [7] Sir Arturo ataca a Goblin: d20=9 (total 14) -> acierta, 8 de daño  [Goblin: 2 PV]
   [8] Goblin ataca a Sir Arturo: d20=10 (total 13) -> falla  [Sir Arturo: 24 PV]
   [9] Sir Arturo ataca a Goblin: d20=11 (total 16) -> acierta, 8 de daño  [Goblin: 0 PV]
   * Ganador: Sir Arturo (24/30 PV) en 9 ataques.

  Verificación: el consumidor solo conoce la abstracción
----------------------------------------------------------------------
   * Dependencia de ServicioDeCombate: dado : Dado (interfaz)
   * Constructor (punto de inyección): ServicioDeCombate(Dado)
   * ¿Campos y constructor dependen solo de interfaces? SÍ
   * La misma clase ServicioDeCombate resolvió los dos duelos: solo cambió el Dado inyectado.
   * Para agregar otro dado basta crear «implements Dado» e inyectarlo en RaizDeComposicion.

Fin de la aventura. ¡Gracias por jugar en el Reino de Patrones!
```

> El modo normal usa una semilla fija (7) para que la salida sea reproducible.
> `new DadoAleatorio()` sin semilla da un combate distinto en cada partida.

---

## 📐 Diagramas UML

Se entregan **únicamente en formato SVG** dentro de [`docs/uml/`](docs/uml/).

| Diagrama de clases (roles del patrón) | Diagrama de secuencia (caso de uso) |
|:-:|:-:|
| [<img src="docs/uml/diagrama-clases.svg" width="420">](docs/uml/diagrama-clases.svg) | [<img src="docs/uml/diagrama-secuencia.svg" width="420">](docs/uml/diagrama-secuencia.svg) |

Notación explicada en [docs/diagramas-uml.md](docs/diagramas-uml.md).

---

## 🧪 Pruebas

**13 pruebas superadas · 0 fallidas** · compilación con `javac -Xlint:all` sin avisos.

- ✅ El consumidor depende **solo de la interfaz** `Dado` (campos y constructor, por reflexión).
- ✅ No se puede crear `ServicioDeCombate` sin inyectarle un dado.
- ✅ La dependencia se **sustituye por un doble de prueba** (`DadoEspia`) sin tocar el consumidor.
- ✅ Reglas del combate: acierto, fallo, crítico (daño doble) y pifia.
- ✅ El **mismo caso de uso** funciona con `DadoCargado` y con `DadoAleatorio`.
- ✅ Validaciones de los dados, de la raíz de composición y de los combatientes.

Detalle y resultado completo en [docs/pruebas.md](docs/pruebas.md).

---

## 🤖 Flujo agéntico

El caso de uso se construyó con un **flujo agéntico para Claude Code**: un
orquestador (`/construir-caso-de-uso`) coordina a **5 agentes especializados**
(analista, desarrollador, probador, documentador y revisor), y el **equipo
valida** cada resultado antes de entregarlo.

![Flujo agéntico](docs/flujo_agentico/diagrama-flujo-agentico.png)

Objetivo, entradas, pasos, agentes y herramientas, archivos generados y
validación humana: **[docs/flujo_agentico.md](docs/flujo_agentico.md)**.

---

## 📚 Documentación

| Documento | Contenido |
|---|---|
| [docs/flujo_agentico.md](docs/flujo_agentico.md) | Flujo de trabajo asistido por IA y validación humana |
| [docs/uml/](docs/uml/) | Diagrama de clases y diagrama de secuencia (SVG) |
| [docs/infografia_patron.png](docs/infografia_patron.png) | Infografía: definición, funcionamiento, cuándo usarlo, ventajas y limitaciones |
| [docs/inyeccion-de-dependencias.md](docs/inyeccion-de-dependencias.md) | Definición, caso de uso, participantes, código, ventajas y limitaciones |
| [docs/guia-de-ejecucion.md](docs/guia-de-ejecucion.md) | Requisitos, ejecución y solución de problemas |
| [docs/pruebas.md](docs/pruebas.md) | Estrategia de pruebas y resultados |
| [CLAUDE.md](CLAUDE.md) | Reglas comunes que respetan todos los agentes |

---

## ✅ Cumplimiento de la tarea

**Criterios de aceptación del patrón Dependency Injection**

| Criterio | Dónde se cumple |
|---|---|
| Inyecta la dependencia mediante una interfaz, por constructor; el consumidor no instancia ni localiza la clase concreta | `ServicioDeCombate(Dado dado)`; el único campo es `Dado` (interfaz), verificado en la demo y en la prueba 1 |
| Mantiene la composición fuera del consumidor y demuestra el mismo caso de uso con dos implementaciones intercambiables | `RaizDeComposicion` crea `DadoCargado` y `DadoAleatorio`; `librarDuelo` se ejecuta con ambos ([salida](#salida-del-programa)) |
| Explica en el README cómo la inyección reduce el acoplamiento y facilita sustituir dependencias | [Sección del README](#-cómo-la-inyección-reduce-el-acoplamiento-y-facilita-sustituir-dependencias) |

**Entregables obligatorios**

| # | Entregable | Dónde |
|:-:|---|---|
| 1 | URL del repositorio Git | [`https://github.com/ManuelPCMX/DependencyInjection-`](https://github.com/ManuelPCMX/DependencyInjection-) |
| 2 | Código Java ejecutable, organizado en carpetas y en español | [`codigo-fuente/`](codigo-fuente/), [`pruebas/`](pruebas/), [`scripts/`](scripts/) |
| 3 | README con problema, caso de uso, patrón, estructura, requisitos y ejecución | Este archivo |
| 4 | `docs/flujo_agentico.md` | [docs/flujo_agentico.md](docs/flujo_agentico.md) |
| 5 | UML de clases y de secuencia, solo SVG, en `docs/uml/` | [docs/uml/](docs/uml/) |
| 6 | `docs/infografia_patron.png` | [docs/infografia_patron.png](docs/infografia_patron.png) |

---

## 🛠️ Tecnologías y referencias

**Tecnologías:** Java 17+ (OpenJDK 26) · PowerShell / Bash · SVG · Git · Claude Code (agentes y comandos).

**Referencias**
- Fowler, M. (2004). *Inversion of Control Containers and the Dependency Injection pattern*. https://martinfowler.com/articles/injection.html
- Seemann, M. y van Deursen, S. (2019). *Dependency Injection: Principles, Practices, and Patterns*. Manning.
- Martin, R. C. (2017). *Clean Architecture*. Prentice Hall (Principio de Inversión de Dependencias).
- Nystrom, R. (2014). *Game Programming Patterns*. https://gameprogrammingpatterns.com

---

<p align="center">⚔️ Reino de Patrones · Patrón Dependency Injection · Ingeniería de Software</p>
