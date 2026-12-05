package rpg.pruebas;

import rpg.patrones.inyeccion.Dado;

/**
 * Doble de prueba: <b>tercera implementación</b> de {@link Dado}, que solo
 * existe en las pruebas.
 *
 * <p>Siempre devuelve el mismo valor y además <b>registra</b> cuántas veces
 * se lanzó y con cuántas caras. Demuestra que el consumidor se puede probar
 * sustituyendo su dependencia, sin modificar su código.</p>
 */
final class DadoEspia implements Dado {

    private final int valorFijo;
    private int lanzamientos;
    private int ultimasCaras;

    /** @param valorFijo valor que devolverá en cada tirada */
    DadoEspia(int valorFijo) {
        this.valorFijo = valorFijo;
    }

    /** {@inheritDoc} */
    @Override
    public int lanzar(int caras) {
        lanzamientos++;
        ultimasCaras = caras;
        return valorFijo;
    }

    /** {@inheritDoc} */
    @Override
    public String describir() {
        return "DadoEspia (siempre " + valorFijo + ")";
    }

    /** @return cuántas veces se lanzó el dado */
    int obtenerLanzamientos() {
        return lanzamientos;
    }

    /** @return caras pedidas en el último lanzamiento */
    int obtenerUltimasCaras() {
        return ultimasCaras;
    }
}
