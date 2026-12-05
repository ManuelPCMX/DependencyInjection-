package rpg;

import rpg.patrones.inyeccion.DemostracionInyeccion;

/**
 * Punto de entrada del proyecto <b>"Reino de Patrones - Dependency Injection"</b>.
 *
 * <p>Ejecuta paso a paso el caso de uso del patrón <b>Inyección de
 * Dependencias</b>: <i>Duelo en el reino</i>.</p>
 *
 * <p>Uso: {@code java rpg.Principal [tutorial|normal]}. Sin argumento se
 * muestran las dos implementaciones del dado.</p>
 */
public final class Principal {

    /** Clase de arranque: no se instancia. */
    private Principal() {
    }

    /**
     * Método principal: ejecuta la demostración del patrón.
     *
     * @param argumentos opcional: {@code tutorial} o {@code normal}
     */
    public static void main(String[] argumentos) {
        String modo = argumentos.length > 0 ? argumentos[0] : null;
        try {
            DemostracionInyeccion.ejecutar(modo);
        } catch (IllegalArgumentException error) {
            System.out.println("Error: " + error.getMessage());
            System.exit(1);
        }

        System.out.println();
        System.out.println("Fin de la aventura. ¡Gracias por jugar en el Reino de Patrones!");
    }
}
