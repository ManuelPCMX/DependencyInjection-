package rpg.patrones.inyeccion;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * INYECCIÓN DE DEPENDENCIAS — <b>Consumidor</b> (cliente de la dependencia).
 *
 * <p><b>Problema:</b> para resolver un ataque el combate necesita tirar un
 * dado. Si esta clase hiciera {@code new DadoAleatorio()}, quedaría atada al
 * azar: no se podría tener un modo tutorial guionizado ni probar el combate
 * con resultados predecibles sin modificar esta clase.</p>
 *
 * <p><b>Solución:</b> el servicio depende solo de la interfaz {@link Dado} y
 * recibe la implementación <b>por su constructor</b>. Nunca crea ni busca un
 * dado concreto: quien lo construye (la {@link RaizDeComposicion}) decide
 * cuál usar.</p>
 *
 * <p>Reglas del combate (estilo d20):</p>
 * <ul>
 *   <li>Se tira un d20 y se suma el bono de ataque del atacante.</li>
 *   <li>Si el total iguala o supera la defensa del rival, el ataque acierta.</li>
 *   <li>Un 20 natural es <b>crítico</b>: acierta siempre y hace daño doble.</li>
 *   <li>Un 1 natural es una <b>pifia</b>: falla siempre.</li>
 * </ul>
 */
public final class ServicioDeCombate {

    /** Caras del dado que se usa en cada ataque. */
    public static final int CARAS_DEL_DADO = 20;

    /** Límite de rondas de un duelo, para que nunca sea infinito. */
    public static final int MAXIMO_DE_RONDAS = 20;

    /** Dependencia: solo se conoce la ABSTRACCIÓN, nunca la clase concreta. */
    private final Dado dado;

    /**
     * Inyección por constructor: la dependencia llega desde fuera.
     *
     * @param dado implementación del dado que usará el combate
     * @throws NullPointerException si no se inyecta ningún dado
     */
    public ServicioDeCombate(Dado dado) {
        this.dado = Objects.requireNonNull(dado, "Se debe inyectar un Dado en el ServicioDeCombate.");
    }

    /**
     * Resuelve un ataque de un combatiente contra otro.
     *
     * @param atacante quien ataca (debe estar vivo)
     * @param defensor quien recibe el ataque (debe estar vivo)
     * @return el resultado del ataque
     * @throws IllegalArgumentException si falta un combatiente o se ataca a sí mismo
     * @throws IllegalStateException    si alguno de los dos ya fue derrotado
     */
    public ResultadoDeAtaque atacar(Combatiente atacante, Combatiente defensor) {
        if (atacante == null || defensor == null) {
            throw new IllegalArgumentException("El ataque necesita un atacante y un defensor.");
        }
        if (atacante == defensor) {
            throw new IllegalArgumentException("Un combatiente no puede atacarse a sí mismo.");
        }
        if (!atacante.estaVivo() || !defensor.estaVivo()) {
            throw new IllegalStateException("Un combatiente derrotado no puede participar en el ataque.");
        }

        int tirada = dado.lanzar(CARAS_DEL_DADO); // única interacción con la dependencia
        int total = tirada + atacante.obtenerBonoAtaque();
        boolean critico = tirada == CARAS_DEL_DADO;
        boolean pifia = tirada == 1;
        boolean acierto = critico || (!pifia && total >= defensor.obtenerDefensa());
        int danio = acierto ? atacante.obtenerDanio() * (critico ? 2 : 1) : 0;

        defensor.recibirDanio(danio);
        return new ResultadoDeAtaque(atacante.obtenerNombre(), defensor.obtenerNombre(),
                tirada, total, acierto, critico, danio, defensor.obtenerVida());
    }

    /**
     * Caso de uso completo: <b>resolver un duelo</b>. Los combatientes se
     * atacan por turnos (empieza el primero) hasta que uno cae o se alcanza
     * {@link #MAXIMO_DE_RONDAS}.
     *
     * @param primero combatiente que ataca primero
     * @param segundo combatiente que responde
     * @return la lista de ataques en el orden en que ocurrieron
     */
    public List<ResultadoDeAtaque> librarDuelo(Combatiente primero, Combatiente segundo) {
        List<ResultadoDeAtaque> ataques = new ArrayList<>();
        for (int ronda = 1; ronda <= MAXIMO_DE_RONDAS; ronda++) {
            ataques.add(atacar(primero, segundo));
            if (!segundo.estaVivo()) {
                break;
            }
            ataques.add(atacar(segundo, primero));
            if (!primero.estaVivo()) {
                break;
            }
        }
        return ataques;
    }

    /** @return descripción del dado inyectado (solo para mostrarla en la consola) */
    public String describirDado() {
        return dado.describir();
    }
}
