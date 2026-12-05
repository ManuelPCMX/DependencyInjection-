package rpg.patrones.inyeccion;

import java.util.List;

/**
 * INYECCIÓN DE DEPENDENCIAS — <b>Implementación concreta #2</b>: dado cargado.
 *
 * <p>Es el dado del <b>modo tutorial</b>: devuelve una secuencia de tiradas
 * fijada de antemano (guion). Así el jugador novato ve siempre el mismo
 * combate de ejemplo: un golpe crítico, un fallo, un acierto normal…</p>
 *
 * <p>Cuando la secuencia se termina, vuelve a empezar desde el principio.
 * También sirve en las pruebas automáticas, porque hace el combate
 * <b>predecible</b>.</p>
 */
public final class DadoCargado implements Dado {

    /** Tiradas guionizadas, en el orden en que se devolverán. */
    private final List<Integer> secuencia;

    /** Posición de la próxima tirada dentro de la secuencia. */
    private int posicion;

    /**
     * Crea un dado cargado con una secuencia fija de resultados.
     *
     * @param secuencia tiradas que devolverá, en orden (cada una mayor o igual que 1)
     * @throws IllegalArgumentException si la secuencia está vacía o tiene valores menores que 1
     */
    public DadoCargado(List<Integer> secuencia) {
        if (secuencia == null || secuencia.isEmpty()) {
            throw new IllegalArgumentException("El dado cargado necesita al menos una tirada.");
        }
        for (Integer valor : secuencia) {
            if (valor == null || valor < 1) {
                throw new IllegalArgumentException("Cada tirada del dado cargado debe ser 1 o mayor.");
            }
        }
        this.secuencia = List.copyOf(secuencia);
    }

    /**
     * {@inheritDoc}
     *
     * @throws IllegalArgumentException si {@code caras} es menor que 2
     * @throws IllegalStateException    si la tirada guionizada no cabe en un dado de esas caras
     */
    @Override
    public int lanzar(int caras) {
        if (caras < 2) {
            throw new IllegalArgumentException("Un dado debe tener al menos 2 caras.");
        }
        int valor = secuencia.get(posicion);
        posicion = (posicion + 1) % secuencia.size();
        if (valor > caras) {
            throw new IllegalStateException(
                    "La tirada guionizada " + valor + " no existe en un dado de " + caras + " caras.");
        }
        return valor;
    }

    /** {@inheritDoc} */
    @Override
    public String describir() {
        return "DadoCargado (guion " + secuencia + ")";
    }
}
