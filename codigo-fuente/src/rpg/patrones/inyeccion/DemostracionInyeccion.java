package rpg.patrones.inyeccion;

import rpg.utilidades.Consola;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Demostración del caso de uso de Inyección de Dependencias:
 * <b>"Resolver un duelo con tiradas de dado"</b>.
 *
 * <p>Ejecuta el <b>mismo caso de uso</b> ({@link ServicioDeCombate#librarDuelo})
 * con <b>dos implementaciones intercambiables</b> de {@link Dado}, que arma
 * la {@link RaizDeComposicion}. Al final comprueba en ejecución que el
 * consumidor solo depende de la abstracción.</p>
 */
public final class DemostracionInyeccion {

    /** Semilla fija del modo normal: la salida es reproducible. */
    public static final long SEMILLA_DEMOSTRACION = 7L;

    /** Clase de demostración: no se instancia. */
    private DemostracionInyeccion() {
    }

    /**
     * Ejecuta la demostración completa: modo tutorial, modo normal y la
     * verificación del desacoplamiento.
     */
    public static void ejecutar() {
        ejecutar(null);
    }

    /**
     * Ejecuta la demostración.
     *
     * @param modo {@code "tutorial"}, {@code "normal"} o {@code null} para ambos
     * @throws IllegalArgumentException si el modo no existe
     */
    public static void ejecutar(String modo) {
        // La composición ocurre primero (y fuera del consumidor): un modo
        // inválido se detecta antes de mostrar nada.
        Map<String, ServicioDeCombate> servicios = new LinkedHashMap<>();
        if (modo == null) {
            // El MISMO caso de uso con DOS implementaciones intercambiables.
            servicios.put("modo tutorial", RaizDeComposicion.crearCombateModoTutorial());
            servicios.put("modo normal", RaizDeComposicion.crearCombateModoNormal(SEMILLA_DEMOSTRACION));
        } else {
            servicios.put("modo " + modo.trim(), RaizDeComposicion.crearCombate(modo, SEMILLA_DEMOSTRACION));
        }

        Consola.titulo("Patrón Dependency Injection  -  Duelo en el reino");

        Consola.subtitulo("Composición de objetos (fuera del consumidor)");
        Consola.info("RaizDeComposicion crea el Dado concreto y lo inyecta por el constructor de ServicioDeCombate.");
        Consola.info("ServicioDeCombate solo conoce la interfaz Dado: no hace «new» ni busca la clase concreta.");

        int numero = 1;
        for (Map.Entry<String, ServicioDeCombate> entrada : servicios.entrySet()) {
            ejecutarCasoDeUso(numero++, entrada.getKey(), entrada.getValue());
        }

        verificarDesacoplamiento(servicios.size());
    }

    /**
     * Caso de uso: Sir Arturo, caballero del rey, se enfrenta a un goblin. El código es
     * idéntico para cualquier dado; solo cambia el servicio recibido.
     *
     * @param numero   número de la implementación mostrada
     * @param nombre   nombre del modo de juego
     * @param servicio servicio de combate con el dado ya inyectado
     */
    private static void ejecutarCasoDeUso(int numero, String nombre, ServicioDeCombate servicio) {
        Consola.subtitulo("Implementación inyectada #" + numero + " (" + nombre + "): " + servicio.describirDado());

        Combatiente heroe = new Combatiente("Sir Arturo", 30, 5, 15, 8);
        Combatiente goblin = new Combatiente("Goblin", 18, 3, 12, 6);
        Consola.info("En combate: " + heroe + "  vs  " + goblin);

        List<ResultadoDeAtaque> ataques = servicio.librarDuelo(heroe, goblin);
        for (int i = 0; i < ataques.size(); i++) {
            Consola.paso(i + 1, ataques.get(i).toString());
        }

        Combatiente ganador = heroe.estaVivo() ? heroe : goblin;
        boolean hayGanador = !heroe.estaVivo() || !goblin.estaVivo();
        Consola.info(hayGanador
                ? "Ganador: " + ganador + " en " + ataques.size() + " ataques."
                : "Empate: nadie cayó en " + ServicioDeCombate.MAXIMO_DE_RONDAS + " rondas.");
    }

    /**
     * Comprueba con reflexión que {@link ServicioDeCombate} solo depende de
     * interfaces: sus campos y su constructor no mencionan clases concretas.
     *
     * @param implementacionesMostradas cuántos dados distintos se usaron en la demostración
     */
    private static void verificarDesacoplamiento(int implementacionesMostradas) {
        Consola.subtitulo("Verificación: el consumidor solo conoce la abstracción");

        boolean soloAbstracciones = true;
        for (Field campo : ServicioDeCombate.class.getDeclaredFields()) {
            if (Modifier.isStatic(campo.getModifiers())) {
                continue; // las constantes no son dependencias
            }
            Class<?> tipo = campo.getType();
            Consola.info("Dependencia de ServicioDeCombate: " + campo.getName() + " : "
                    + tipo.getSimpleName() + (tipo.isInterface() ? " (interfaz)" : " (clase concreta)"));
            soloAbstracciones &= tipo.isInterface();
        }
        for (Constructor<?> constructor : ServicioDeCombate.class.getConstructors()) {
            StringBuilder parametros = new StringBuilder();
            for (Class<?> parametro : constructor.getParameterTypes()) {
                parametros.append(parametros.length() == 0 ? "" : ", ").append(parametro.getSimpleName());
                soloAbstracciones &= parametro.isInterface();
            }
            Consola.info("Constructor (punto de inyección): ServicioDeCombate(" + parametros + ")");
        }

        Consola.info("¿Campos y constructor dependen solo de interfaces? " + siNo(soloAbstracciones));
        if (implementacionesMostradas > 1) {
            Consola.info("La misma clase ServicioDeCombate resolvió los dos duelos: solo cambió el Dado inyectado.");
        }
        Consola.info("Para agregar otro dado basta crear «implements Dado» e inyectarlo en RaizDeComposicion.");
    }

    /**
     * Convierte un valor lógico en texto para la consola.
     *
     * @param valor condición comprobada
     * @return "SÍ" o "NO"
     */
    private static String siNo(boolean valor) {
        return valor ? "SÍ" : "NO";
    }
}
