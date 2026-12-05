package rpg.patrones.inyeccion;

import java.util.List;
import java.util.Locale;

/**
 * INYECCIÓN DE DEPENDENCIAS — <b>Inyector</b> (raíz de composición).
 *
 * <p>Es el <b>único lugar</b> del programa que conoce las clases concretas
 * {@link DadoAleatorio} y {@link DadoCargado}. Aquí se crean los objetos y
 * se conectan entre sí: se construye el dado elegido y se le entrega al
 * {@link ServicioDeCombate} por su constructor.</p>
 *
 * <p>Cambiar de dado (o agregar uno nuevo) solo modifica esta clase; el
 * consumidor no se toca. Es el «inyector manual»: hace a mano lo que en
 * proyectos grandes hacen contenedores como Spring o Guice.</p>
 */
public final class RaizDeComposicion {

    /**
     * Guion del modo tutorial: crítico del héroe, fallo del goblin, pifia del
     * héroe, acierto del goblin y golpe final del héroe.
     */
    public static final List<Integer> GUION_TUTORIAL = List.of(20, 4, 1, 14, 9);

    /** Clase de composición: no se instancia. */
    private RaizDeComposicion() {
    }

    /**
     * Arma el combate del <b>modo tutorial</b>: inyecta un {@link DadoCargado}.
     *
     * @return servicio de combate con el dado guionizado
     */
    public static ServicioDeCombate crearCombateModoTutorial() {
        Dado dado = new DadoCargado(GUION_TUTORIAL);
        return new ServicioDeCombate(dado);
    }

    /**
     * Arma el combate del <b>modo normal</b>: inyecta un {@link DadoAleatorio}.
     *
     * @param semilla semilla del azar (fija para que la demostración sea reproducible)
     * @return servicio de combate con el dado aleatorio
     */
    public static ServicioDeCombate crearCombateModoNormal(long semilla) {
        Dado dado = new DadoAleatorio(semilla);
        return new ServicioDeCombate(dado);
    }

    /**
     * Elige la implementación según el modo pedido al ejecutar el programa.
     *
     * @param modo    {@code "tutorial"} o {@code "normal"} (sin distinguir mayúsculas)
     * @param semilla semilla para el modo normal
     * @return servicio de combate configurado para ese modo
     * @throws IllegalArgumentException si el modo no existe
     */
    public static ServicioDeCombate crearCombate(String modo, long semilla) {
        if (modo == null) {
            throw new IllegalArgumentException("Se debe indicar un modo de juego.");
        }
        return switch (modo.trim().toLowerCase(Locale.ROOT)) {
            case "tutorial" -> crearCombateModoTutorial();
            case "normal" -> crearCombateModoNormal(semilla);
            default -> throw new IllegalArgumentException(
                    "Modo desconocido: " + modo + ". Use «tutorial» o «normal».");
        };
    }
}
