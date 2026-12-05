package rpg.patrones.inyeccion;

/**
 * Resultado de un ataque: qué salió en el dado y qué pasó en el combate.
 *
 * <p>Es un dato inmutable ({@code record}) que devuelve el consumidor
 * {@link ServicioDeCombate}. No forma parte de los roles del patrón.</p>
 *
 * @param atacante      nombre de quien ataca
 * @param defensor      nombre de quien recibe el ataque
 * @param tirada        número que salió en el d20
 * @param total         tirada más el bono de ataque
 * @param acierto       {@code true} si el ataque impactó
 * @param critico       {@code true} si la tirada fue un 20 natural (daño doble)
 * @param danio         daño causado (0 si falló)
 * @param vidaRestante  puntos de vida del defensor después del ataque
 */
public record ResultadoDeAtaque(String atacante, String defensor, int tirada, int total,
                                boolean acierto, boolean critico, int danio, int vidaRestante) {

    /** @return descripción del ataque lista para mostrarse en la consola */
    @Override
    public String toString() {
        String desenlace;
        if (critico) {
            desenlace = "¡CRÍTICO! " + danio + " de daño";
        } else if (acierto) {
            desenlace = "acierta, " + danio + " de daño";
        } else if (tirada == 1) {
            desenlace = "¡pifia! falla automáticamente";
        } else {
            desenlace = "falla";
        }
        return atacante + " ataca a " + defensor + ": d20=" + tirada + " (total " + total + ") -> "
                + desenlace + "  [" + defensor + ": " + vidaRestante + " PV]";
    }
}
