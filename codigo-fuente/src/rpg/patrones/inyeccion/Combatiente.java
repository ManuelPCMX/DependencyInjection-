package rpg.patrones.inyeccion;

/**
 * Entidad del juego: un <b>combatiente</b> (héroe o enemigo) que participa en
 * un duelo.
 *
 * <p>No forma parte de los roles del patrón: es el dato sobre el que trabaja
 * el consumidor {@link ServicioDeCombate}. Sus puntos de vida (PV) cambian al
 * recibir daño; el resto de sus atributos son fijos.</p>
 */
public final class Combatiente {

    private final String nombre;
    private final int vidaMaxima;
    private final int bonoAtaque;
    private final int defensa;
    private final int danio;
    private int vida;

    /**
     * Crea un combatiente con la vida completa.
     *
     * @param nombre     nombre que se muestra en el combate
     * @param vidaMaxima puntos de vida iniciales (mayor que 0)
     * @param bonoAtaque valor que se suma a la tirada del d20 al atacar (0 o más)
     * @param defensa    valor que el rival debe igualar o superar para acertar (mayor que 0)
     * @param danio      daño que causa un ataque acertado (mayor que 0)
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public Combatiente(String nombre, int vidaMaxima, int bonoAtaque, int defensa, int danio) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El combatiente necesita un nombre.");
        }
        if (vidaMaxima <= 0 || defensa <= 0 || danio <= 0) {
            throw new IllegalArgumentException("La vida, la defensa y el daño deben ser mayores que 0.");
        }
        if (bonoAtaque < 0) {
            throw new IllegalArgumentException("El bono de ataque no puede ser negativo.");
        }
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vida = vidaMaxima;
        this.bonoAtaque = bonoAtaque;
        this.defensa = defensa;
        this.danio = danio;
    }

    /**
     * Resta puntos de vida. La vida nunca baja de 0.
     *
     * @param puntos daño recibido (0 o más)
     * @throws IllegalArgumentException si el daño es negativo
     */
    public void recibirDanio(int puntos) {
        if (puntos < 0) {
            throw new IllegalArgumentException("El daño recibido no puede ser negativo.");
        }
        vida = Math.max(0, vida - puntos);
    }

    /** @return {@code true} si el combatiente aún tiene puntos de vida */
    public boolean estaVivo() {
        return vida > 0;
    }

    /** @return nombre del combatiente */
    public String obtenerNombre() {
        return nombre;
    }

    /** @return puntos de vida actuales */
    public int obtenerVida() {
        return vida;
    }

    /** @return bono que se suma a la tirada de ataque */
    public int obtenerBonoAtaque() {
        return bonoAtaque;
    }

    /** @return defensa que el rival debe alcanzar para acertar */
    public int obtenerDefensa() {
        return defensa;
    }

    /** @return daño de un ataque acertado (sin crítico) */
    public int obtenerDanio() {
        return danio;
    }

    /** @return descripción legible, por ejemplo {@code "Sir Arturo (24/30 PV)"} */
    @Override
    public String toString() {
        return nombre + " (" + vida + "/" + vidaMaxima + " PV)";
    }
}
