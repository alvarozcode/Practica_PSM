package ahorcado;

/**
 * Competición entre dos jugadores: en cada partida uno propone la palabra
 * y el otro la adivina, y los papeles se alternan.
 */
public class Competicion {

    private final Jugador[] jugadores;
    private int proponente;

    public Competicion(Jugador primero, Jugador segundo) {
        this.jugadores = new Jugador[] {primero, segundo};
        this.proponente = 0;
    }

    /** Jugador que escribe la palabra secreta en la partida actual. */
    public Jugador getProponente() {
        return jugadores[proponente];
    }

    /** Jugador que adivina la palabra en la partida actual. */
    public Jugador getAdivinador() {
        return jugadores[1 - proponente];
    }

    /** Cambia los papeles para la siguiente partida. */
    public void alternarPapeles() {
        proponente = 1 - proponente;
    }
}
