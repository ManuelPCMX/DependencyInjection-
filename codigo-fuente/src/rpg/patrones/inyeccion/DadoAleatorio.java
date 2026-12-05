package rpg.patrones.inyeccion;

import java.util.Random;

/**
 * INYECCIÓN DE DEPENDENCIAS — <b>Implementación concreta #1</b>: dado al azar.
 *
 * <p>Es el dado del <b>modo normal</b> del juego: cada tirada es aleatoria.
 * Se puede crear con una semilla para que la secuencia sea reproducible
 * (útil para que la demostración siempre muestre la misma salida).</p>
 *
 * <p>El consumidor {@link ServicioDeCombate} nunca crea esta clase: la recibe
 * ya construida desde la {@link RaizDeComposicion}.</p>
 */
public final class DadoAleatorio implements Dado {

    /** Generador de números al azar de Java. */
    private final Random generador;

    /** Descripción que se muestra en la consola. */
    private final String descripcion;

    /** Crea un dado totalmente aleatorio (la secuencia cambia en cada partida). */
    public DadoAleatorio() {
        this.generador = new Random();
        this.descripcion = "DadoAleatorio (azar)";
    }

    /**
     * Crea un dado aleatorio con una semilla fija: la secuencia de tiradas
     * parece aleatoria, pero se repite igual en cada ejecución.
     *
     * @param semilla valor inicial del generador
     */
    public DadoAleatorio(long semilla) {
        this.generador = new Random(semilla);
        this.descripcion = "DadoAleatorio (azar, semilla " + semilla + ")";
    }

    /** {@inheritDoc} */
    @Override
    public int lanzar(int caras) {
        validarCaras(caras);
        return generador.nextInt(caras) + 1;
    }

    /** {@inheritDoc} */
    @Override
    public String describir() {
        return descripcion;
    }

    /**
     * Comprueba que el dado tenga al menos 2 caras.
     *
     * @param caras cantidad de caras pedida
     * @throws IllegalArgumentException si es menor que 2
     */
    private static void validarCaras(int caras) {
        if (caras < 2) {
            throw new IllegalArgumentException("Un dado debe tener al menos 2 caras.");
        }
    }
}
