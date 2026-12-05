# Especificación de caso de uso · Dependency Injection

## 1. Datos generales
| Campo | Valor |
|---|---|
| Patrón | Dependency Injection (Inyección de Dependencias) |
| Temática | Videojuego de rol (RPG) «Reino de Patrones» |
| Caso de uso | Resolver un duelo con tiradas de dado |
| Paquete Java | `rpg.patrones.inyeccion` |

## 2. Problema
Para resolver cada ataque, el combate tira un d20. Si el servicio de combate
creara su propio dado aleatorio, quedaría atado al azar: no se podría ofrecer
un **modo tutorial** con un combate guionizado ni **probar** las reglas con
resultados predecibles sin modificar el servicio.

## 3. Solución con el patrón
El servicio depende solo de la interfaz `Dado` y la recibe **por constructor**.
Una **raíz de composición** decide qué dado concreto crear (aleatorio para el
modo normal, cargado para el tutorial) y lo inyecta. El mismo caso de uso se
ejecuta con cualquiera de los dos dados sin cambiar el servicio.

## 4. Clases y roles
| Clase | Tipo | Rol en el patrón | Responsabilidad |
|---|---|---|---|
| `Dado` | interfaz | **Abstracción** | Declarar `lanzar(caras)` y `describir()` |
| `DadoAleatorio` | clase | **Implementación #1** | Tiradas al azar (modo normal), con semilla opcional |
| `DadoCargado` | clase | **Implementación #2** | Tiradas guionizadas (modo tutorial) |
| `ServicioDeCombate` | clase | **Consumidor** | Reglas del combate; recibe el `Dado` por constructor |
| `RaizDeComposicion` | clase | **Inyector / raíz de composición** | Crear el dado concreto e inyectarlo |
| `Combatiente` | clase | Entidad | Vida, bono de ataque, defensa y daño |
| `ResultadoDeAtaque` | record | Dato de salida | Tirada, acierto, crítico, daño, vida restante |
| `DemostracionInyeccion` | clase | Cliente | Ejecuta el caso de uso con los dos dados |

## 5. Flujo del caso de uso
1. La raíz de composición crea un `DadoCargado` con el guion del tutorial y lo
   inyecta en un `ServicioDeCombate`.
2. Sir Arturo (30 PV, +5, defensa 15, daño 8) se bate en duelo con un Goblin
   (18 PV, +3, defensa 12, daño 6): crítico, fallo, pifia, acierto y golpe final.
3. La raíz de composición crea un `DadoAleatorio` (semilla 7) y lo inyecta en
   otro `ServicioDeCombate`; se repite **exactamente el mismo caso de uso**.
4. Se verifica con reflexión que el consumidor solo depende de la interfaz.

## 6. Casos de prueba
| # | Descripción | Resultado esperado |
|---|---|---|
| 1 | Campos y constructor de `ServicioDeCombate` | Solo tipos interfaz; constructor único `(Dado)` |
| 2 | Crear el servicio sin dado | `NullPointerException` |
| 3 | Inyectar un doble de prueba (`DadoEspia`) | Se lanza una vez por ataque con 20 caras |
| 4 | Total igual / menor que la defensa | Acierta / falla |
| 5 | Tirada 20 | Crítico con daño doble |
| 6 | Tirada 1 | Pifia: falla siempre |
| 7 | Duelo con `DadoCargado` (tutorial) | 5 ataques, gana Sir Arturo con 24 PV |
| 8 | Duelo con `DadoAleatorio` | Tiradas entre 1 y 20; el duelo termina |
| 9 | `DadoAleatorio` con la misma semilla | Misma secuencia |
| 10 | `DadoCargado` | Sigue el guion y vuelve a empezar |
| 11 | `DadoCargado` inválido | Rechaza guion vacío, valores < 1 y tiradas mayores que las caras |
| 12 | Modo de juego desconocido | `IllegalArgumentException` |
| 13 | Combatiente derrotado | No puede atacar ni ser atacado |

## 7. Criterios de aceptación
- [x] Compila sin avisos.
- [x] Todas las pruebas pasan.
- [x] Todo el código está comentado y en español.
- [x] El consumidor recibe la dependencia por constructor y no instancia la clase concreta.
- [x] La composición ocurre fuera del consumidor y se demuestran dos implementaciones.
