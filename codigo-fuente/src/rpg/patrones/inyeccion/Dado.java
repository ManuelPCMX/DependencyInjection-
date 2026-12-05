package rpg.patrones.inyeccion;

/**
 * INYECCIÓN DE DEPENDENCIAS — <b>Abstracción</b> (interfaz de la dependencia).
 *
 * <p>Es el único tipo que conoce el consumidor {@link ServicioDeCombate}.
 * Define <i>qué</i> se necesita (un número entre 1 y la cantidad de caras),
 * pero no <i>cómo</i> se obtiene. Así se pueden intercambiar las
 * implementaciones sin modificar al consumidor:</p>
 * <ul>
 *   <li>{@link DadoAleatorio}: tiradas al azar (modo normal).</li>
 *   <li>{@link DadoCargado}: tiradas guionizadas (modo tutorial y pruebas).</li>
 * </ul>
 */
public interface Dado {

    /**
     * Lanza el dado.
     *
     * @param caras cantidad de caras del dado (por ejemplo, 20 para un d20)
     * @return un número entre 1 y {@code caras}, ambos incluidos
     * @throws IllegalArgumentException si {@code caras} es menor que 2
     */
    int lanzar(int caras);

    /**
     * Describe la implementación para mostrarla en la consola.
     *
     * @return descripción breve del dado
     */
    String describir();
}
