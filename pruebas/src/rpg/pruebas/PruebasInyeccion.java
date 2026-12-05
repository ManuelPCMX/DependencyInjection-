package rpg.pruebas;

import rpg.patrones.inyeccion.Combatiente;
import rpg.patrones.inyeccion.Dado;
import rpg.patrones.inyeccion.DadoAleatorio;
import rpg.patrones.inyeccion.DadoCargado;
import rpg.patrones.inyeccion.RaizDeComposicion;
import rpg.patrones.inyeccion.ResultadoDeAtaque;
import rpg.patrones.inyeccion.ServicioDeCombate;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.List;

import static rpg.pruebas.Verificador.esVerdadero;
import static rpg.pruebas.Verificador.lanzaExcepcion;
import static rpg.pruebas.Verificador.sonIguales;

/**
 * Pruebas del patrón <b>Inyección de Dependencias</b> ({@link ServicioDeCombate}).
 */
public final class PruebasInyeccion {

    private PruebasInyeccion() {
    }

    /** @return el héroe de las pruebas (vida 30, bono +5, defensa 15, daño 8) */
    private static Combatiente heroe() {
        return new Combatiente("Sir Arturo", 30, 5, 15, 8);
    }

    /** @return el enemigo de las pruebas (vida 18, bono +3, defensa 12, daño 6) */
    private static Combatiente goblin() {
        return new Combatiente("Goblin", 18, 3, 12, 6);
    }

    /**
     * Ejecuta todas las pruebas del patrón.
     *
     * @param v verificador que acumula los resultados
     */
    public static void ejecutar(Verificador v) {
        v.grupo("Dependency Injection - ServicioDeCombate");

        v.prueba("el consumidor depende solo de la interfaz Dado (campos y constructor)", () -> {
            for (Field campo : ServicioDeCombate.class.getDeclaredFields()) {
                if (!Modifier.isStatic(campo.getModifiers())) {
                    esVerdadero(campo.getType().isInterface(),
                            "el campo " + campo.getName() + " debería ser de un tipo interfaz");
                }
            }
            Constructor<?>[] constructores = ServicioDeCombate.class.getConstructors();
            sonIguales(1, constructores.length);
            sonIguales(List.of(Dado.class), List.of(constructores[0].getParameterTypes()));
        });

        v.prueba("el consumidor no puede crearse sin inyectarle un dado", () ->
                lanzaExcepcion(NullPointerException.class, () -> new ServicioDeCombate(null)));

        v.prueba("se puede sustituir la dependencia por un doble de prueba sin tocar el consumidor", () -> {
            DadoEspia espia = new DadoEspia(15);
            ServicioDeCombate servicio = new ServicioDeCombate(espia);
            servicio.atacar(heroe(), goblin());
            servicio.atacar(heroe(), goblin());
            sonIguales(2, espia.obtenerLanzamientos());
            sonIguales(ServicioDeCombate.CARAS_DEL_DADO, espia.obtenerUltimasCaras());
            sonIguales("DadoEspia (siempre 15)", servicio.describirDado());
        });

        v.prueba("total igual o mayor que la defensa acierta; menor, falla", () -> {
            Combatiente goblin = goblin();
            ResultadoDeAtaque acierto = new ServicioDeCombate(new DadoEspia(7)).atacar(heroe(), goblin); // 7+5=12
            esVerdadero(acierto.acierto(), "12 contra defensa 12 debería acertar");
            sonIguales(10, goblin.obtenerVida());
            ResultadoDeAtaque fallo = new ServicioDeCombate(new DadoEspia(6)).atacar(heroe(), goblin);   // 6+5=11
            esVerdadero(!fallo.acierto(), "11 contra defensa 12 debería fallar");
            sonIguales(10, goblin.obtenerVida());
        });

        v.prueba("un 20 natural es crítico: acierta y hace daño doble", () -> {
            ResultadoDeAtaque r = new ServicioDeCombate(new DadoEspia(20)).atacar(goblin(), heroe());
            esVerdadero(r.critico() && r.acierto(), "debería ser crítico");
            sonIguales(12, r.danio());
            sonIguales(18, r.vidaRestante());
        });

        v.prueba("un 1 natural es pifia: falla aunque el bono alcance la defensa", () -> {
            Combatiente fuerte = new Combatiente("Gigante", 50, 30, 10, 10);
            ResultadoDeAtaque r = new ServicioDeCombate(new DadoEspia(1)).atacar(fuerte, goblin());
            esVerdadero(!r.acierto(), "una pifia nunca acierta");
            sonIguales(0, r.danio());
        });

        v.prueba("mismo caso de uso con la implementación #1 (DadoCargado, tutorial)", () -> {
            Combatiente heroe = heroe();
            Combatiente goblin = goblin();
            List<ResultadoDeAtaque> ataques = RaizDeComposicion.crearCombateModoTutorial().librarDuelo(heroe, goblin);
            sonIguales(5, ataques.size());
            esVerdadero(ataques.get(0).critico(), "el guion empieza con un crítico");
            sonIguales(24, heroe.obtenerVida());
            esVerdadero(!goblin.estaVivo(), "el goblin debería caer");
        });

        v.prueba("mismo caso de uso con la implementación #2 (DadoAleatorio, normal)", () -> {
            Combatiente heroe = heroe();
            Combatiente goblin = goblin();
            List<ResultadoDeAtaque> ataques = RaizDeComposicion.crearCombateModoNormal(7L).librarDuelo(heroe, goblin);
            esVerdadero(!ataques.isEmpty(), "el duelo debería tener ataques");
            for (ResultadoDeAtaque r : ataques) {
                esVerdadero(r.tirada() >= 1 && r.tirada() <= 20, "tirada fuera de rango: " + r.tirada());
            }
            esVerdadero(!heroe.estaVivo() || !goblin.estaVivo()
                    || ataques.size() == 2 * ServicioDeCombate.MAXIMO_DE_RONDAS, "el duelo debería terminar");
        });

        v.prueba("DadoAleatorio con la misma semilla repite la secuencia y respeta el rango", () -> {
            Dado a = new DadoAleatorio(42L);
            Dado b = new DadoAleatorio(42L);
            for (int i = 0; i < 100; i++) {
                int tirada = a.lanzar(20);
                sonIguales(tirada, b.lanzar(20));
                esVerdadero(tirada >= 1 && tirada <= 20, "tirada fuera de rango: " + tirada);
            }
        });

        v.prueba("DadoCargado sigue su guion en orden y vuelve a empezar", () -> {
            Dado dado = new DadoCargado(List.of(3, 18));
            sonIguales(3, dado.lanzar(20));
            sonIguales(18, dado.lanzar(20));
            sonIguales(3, dado.lanzar(20));
        });

        v.prueba("DadoCargado rechaza guiones vacíos y tiradas imposibles", () -> {
            lanzaExcepcion(IllegalArgumentException.class, () -> new DadoCargado(List.of()));
            lanzaExcepcion(IllegalArgumentException.class, () -> new DadoCargado(List.of(0)));
            lanzaExcepcion(IllegalStateException.class, () -> new DadoCargado(List.of(25)).lanzar(20));
        });

        v.prueba("la raíz de composición rechaza un modo de juego desconocido", () ->
                lanzaExcepcion(IllegalArgumentException.class, () -> RaizDeComposicion.crearCombate("dificil", 1L)));

        v.prueba("un combatiente derrotado no puede atacar ni ser atacado", () -> {
            Combatiente caido = goblin();
            caido.recibirDanio(100);
            ServicioDeCombate servicio = new ServicioDeCombate(new DadoEspia(10));
            lanzaExcepcion(IllegalStateException.class, () -> servicio.atacar(caido, heroe()));
            lanzaExcepcion(IllegalStateException.class, () -> servicio.atacar(heroe(), caido));
        });
    }
}
