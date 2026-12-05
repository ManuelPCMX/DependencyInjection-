# 🧪 Pruebas · Patrón Dependency Injection

## Estrategia
- **Pruebas unitarias automáticas** escritas en Java puro.
- Se usa un **mini marco de pruebas propio** ([Verificador.java](../pruebas/src/rpg/pruebas/Verificador.java))
  para no depender de JUnit ni de descargas: el proyecto se prueba solo con el JDK.
- Las pruebas aprovechan el propio patrón: inyectan un **doble de prueba**
  ([DadoEspia.java](../pruebas/src/rpg/pruebas/DadoEspia.java)), que es una tercera
  implementación de `Dado` que devuelve siempre el mismo valor y cuenta sus
  lanzamientos. Así las reglas del combate se prueban **sin azar** y **sin
  modificar** `ServicioDeCombate`.
- Verifican la **propiedad esencial del patrón** (el consumidor solo depende de
  la interfaz y la recibe por constructor, comprobado con reflexión) y que el
  **mismo caso de uso** funciona con las dos implementaciones, además de las
  reglas del combate y las validaciones.
- [EjecutorDePruebas.java](../pruebas/src/rpg/pruebas/EjecutorDePruebas.java) termina con
  código de salida `0` si todo pasa y `1` si algo falla (útil para integración continua).

## Cómo ejecutarlas
```powershell
.\scripts\probar.ps1      # Windows
./scripts/probar.sh       # Linux / macOS / Git Bash
```

## Casos de prueba ([PruebasInyeccion.java](../pruebas/src/rpg/pruebas/PruebasInyeccion.java))
| # | Prueba | Qué demuestra |
|---|---|---|
| 1 | El consumidor depende solo de la interfaz `Dado` | Campos y único constructor usan solo interfaces |
| 2 | No se puede crear sin inyectarle un dado | El constructor rechaza `null` |
| 3 | Sustituir la dependencia por un doble de prueba | `DadoEspia` se usa sin tocar el consumidor |
| 4 | Total ≥ defensa acierta; menor, falla | Regla básica del combate |
| 5 | Un 20 natural es crítico | Acierta y hace daño doble |
| 6 | Un 1 natural es pifia | Falla aunque el bono alcance la defensa |
| 7 | Mismo caso de uso con `DadoCargado` | Duelo del tutorial: 5 ataques, gana Sir Arturo |
| 8 | Mismo caso de uso con `DadoAleatorio` | Tiradas entre 1 y 20; el duelo termina |
| 9 | `DadoAleatorio` con la misma semilla | Secuencia reproducible |
| 10 | `DadoCargado` sigue su guion | Orden correcto y vuelve a empezar |
| 11 | `DadoCargado` inválido | Rechaza guion vacío y tiradas imposibles |
| 12 | Modo de juego desconocido | La raíz de composición lanza `IllegalArgumentException` |
| 13 | Combatiente derrotado | No puede atacar ni ser atacado |

## Último resultado
Ejecutado el 04/12/2026 con OpenJDK 26 en Windows 11:
```text
PRUEBAS AUTOMÁTICAS - PATRÓN DEPENDENCY INJECTION

== Dependency Injection - ServicioDeCombate ==
  [OK]    el consumidor depende solo de la interfaz Dado (campos y constructor)
  [OK]    el consumidor no puede crearse sin inyectarle un dado
  [OK]    se puede sustituir la dependencia por un doble de prueba sin tocar el consumidor
  [OK]    total igual o mayor que la defensa acierta; menor, falla
  [OK]    un 20 natural es crítico: acierta y hace daño doble
  [OK]    un 1 natural es pifia: falla aunque el bono alcance la defensa
  [OK]    mismo caso de uso con la implementación #1 (DadoCargado, tutorial)
  [OK]    mismo caso de uso con la implementación #2 (DadoAleatorio, normal)
  [OK]    DadoAleatorio con la misma semilla repite la secuencia y respeta el rango
  [OK]    DadoCargado sigue su guion en orden y vuelve a empezar
  [OK]    DadoCargado rechaza guiones vacíos y tiradas imposibles
  [OK]    la raíz de composición rechaza un modo de juego desconocido
  [OK]    un combatiente derrotado no puede atacar ni ser atacado

------------------------------------------------------------
Pruebas superadas: 13
Pruebas fallidas:  0
RESULTADO: TODAS LAS PRUEBAS PASARON
------------------------------------------------------------
```
Además, el código compila con `javac -Xlint:all` **sin ningún aviso**.
