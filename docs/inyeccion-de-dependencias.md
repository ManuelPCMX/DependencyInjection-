# 💉 Dependency Injection — Duelo en el reino

> **Definición:** la Inyección de Dependencias hace que un objeto **reciba
> desde fuera** las dependencias que necesita (normalmente por su constructor),
> en lugar de crearlas o buscarlas él mismo. El objeto depende de una
> **abstracción**; quién decide la implementación concreta es la **raíz de
> composición**.

![Infografía Dependency Injection](infografia_patron.png)

## 1. Caso de uso en el RPG
| | |
|---|---|
| **Problema** | Cada ataque tira un d20. Si `ServicioDeCombate` hiciera `new DadoAleatorio()`, quedaría atado al azar: no habría modo tutorial guionizado y las reglas no se podrían probar con resultados predecibles sin modificar el servicio. |
| **Solución** | `ServicioDeCombate` recibe un `Dado` (interfaz) por constructor. `RaizDeComposicion` decide si inyecta un `DadoAleatorio` (modo normal) o un `DadoCargado` (modo tutorial). El duelo se resuelve con el mismo código en ambos casos. |

## 2. Estructura UML
### Diagrama de clases
![Diagrama de clases Dependency Injection](uml/diagrama-clases.svg)

### Diagrama de secuencia
![Diagrama de secuencia Dependency Injection](uml/diagrama-secuencia.svg)

## 3. Participantes
| Clase | Rol | Archivo |
|---|---|---|
| `Dado` | **Abstracción** (interfaz) | [Dado.java](../codigo-fuente/src/rpg/patrones/inyeccion/Dado.java) |
| `DadoAleatorio` | **Implementación #1** (modo normal) | [DadoAleatorio.java](../codigo-fuente/src/rpg/patrones/inyeccion/DadoAleatorio.java) |
| `DadoCargado` | **Implementación #2** (modo tutorial) | [DadoCargado.java](../codigo-fuente/src/rpg/patrones/inyeccion/DadoCargado.java) |
| `ServicioDeCombate` | **Consumidor** | [ServicioDeCombate.java](../codigo-fuente/src/rpg/patrones/inyeccion/ServicioDeCombate.java) |
| `RaizDeComposicion` | **Inyector** (raíz de composición) | [RaizDeComposicion.java](../codigo-fuente/src/rpg/patrones/inyeccion/RaizDeComposicion.java) |
| `DemostracionInyeccion` | Cliente | [DemostracionInyeccion.java](../codigo-fuente/src/rpg/patrones/inyeccion/DemostracionInyeccion.java) |
| `Combatiente`, `ResultadoDeAtaque` | Entidad y dato de salida del juego | [Combatiente.java](../codigo-fuente/src/rpg/patrones/inyeccion/Combatiente.java), [ResultadoDeAtaque.java](../codigo-fuente/src/rpg/patrones/inyeccion/ResultadoDeAtaque.java) |
| `DadoEspia` | Doble de prueba (3.ª implementación, solo en pruebas) | [DadoEspia.java](../pruebas/src/rpg/pruebas/DadoEspia.java) |

## 4. Código clave
```java
// Consumidor: solo conoce la interfaz y la recibe por constructor.
public final class ServicioDeCombate {
    private final Dado dado;

    public ServicioDeCombate(Dado dado) {
        this.dado = Objects.requireNonNull(dado, "Se debe inyectar un Dado en el ServicioDeCombate.");
    }

    public ResultadoDeAtaque atacar(Combatiente atacante, Combatiente defensor) {
        int tirada = dado.lanzar(CARAS_DEL_DADO);   // no sabe qué dado es
        ...
    }
}

// Raíz de composición: el ÚNICO lugar que hace «new» de las clases concretas.
public static ServicioDeCombate crearCombateModoTutorial() {
    Dado dado = new DadoCargado(GUION_TUTORIAL);
    return new ServicioDeCombate(dado);
}

public static ServicioDeCombate crearCombateModoNormal(long semilla) {
    Dado dado = new DadoAleatorio(semilla);
    return new ServicioDeCombate(dado);
}
```

**¿Por qué por constructor y no con un *setter*?** La dependencia es
obligatoria: con el constructor el servicio nunca existe sin dado (el
constructor rechaza `null`), el campo puede ser `final` y quien lee la clase ve
de inmediato qué necesita.

## 5. Salida de la demostración (resumen)
```text
Implementación inyectada #1 (modo tutorial): DadoCargado (guion [20, 4, 1, 14, 9])
 [1] Sir Arturo ataca a Goblin: d20=20 (total 25) -> ¡CRÍTICO! 16 de daño  [Goblin: 2 PV]
 ...
 * Ganador: Sir Arturo (24/30 PV) en 5 ataques.

Implementación inyectada #2 (modo normal): DadoAleatorio (azar, semilla 7)
 [1] Sir Arturo ataca a Goblin: d20=17 (total 22) -> acierta, 8 de daño  [Goblin: 10 PV]
 ...
 * Ganador: Sir Arturo (24/30 PV) en 9 ataques.

Verificación: el consumidor solo conoce la abstracción
 * Dependencia de ServicioDeCombate: dado : Dado (interfaz)
 * Constructor (punto de inyección): ServicioDeCombate(Dado)
 * ¿Campos y constructor dependen solo de interfaces? SÍ
```

## 6. Pruebas ([PruebasInyeccion.java](../pruebas/src/rpg/pruebas/PruebasInyeccion.java))
- ✅ El consumidor depende solo de la interfaz `Dado` (comprobado con reflexión).
- ✅ No se puede crear el servicio sin inyectarle un dado.
- ✅ Se sustituye la dependencia por un doble de prueba (`DadoEspia`) sin tocar el consumidor.
- ✅ Reglas del combate: acierto, fallo, crítico (daño doble) y pifia.
- ✅ El mismo duelo funciona con `DadoCargado` y con `DadoAleatorio`.
- ✅ Validaciones de los dados, de la raíz de composición y de los combatientes.

## 7. Ventajas y limitaciones
| 👍 Ventajas | 👎 Limitaciones |
|---|---|
| Bajo acoplamiento: el consumidor depende de una interfaz | Más interfaces y clases que mantener |
| Se sustituye la implementación sin modificar al consumidor | En aplicaciones grandes, armar los objetos a mano se complica (se usa un contenedor: Spring, Guice…) |
| Pruebas fáciles con dobles de prueba | Cuesta seguir qué implementación se usa en tiempo de ejecución |
| Dependencias explícitas en el constructor | Abusar de él crea abstracciones que nadie necesita |

## 8. Relación con otros patrones y principios
- Aplica el **Principio de Inversión de Dependencias** (la «D» de SOLID): los
  módulos de alto nivel dependen de abstracciones, no de detalles.
- La raíz de composición puede usar **Factory Method** o **Abstract Factory**
  para crear las dependencias.
- Es la alternativa recomendada al **Service Locator** (el consumidor buscaría
  su dependencia en un registro global) y a un **Singleton** usado como
  dependencia oculta.
