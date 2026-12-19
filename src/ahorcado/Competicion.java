package ahorcado;

/**
 * Competición al mejor de cinco entre dos jugadores: en cada partida uno
 * propone la palabra y el otro la adivina, y los papeles se alternan.
 * Gana el primero que llega a 3 puntos.
 */
public class Competicion {

    public static final int PUNTOS_PARA_GANAR = 3;

    private final Jugador[] jugadores;
    private int proponente;
    private int partidasJugadas;

    public Competicion(Jugador primero, Jugador segundo) {
        this.jugadores = new Jugador[] {primero, segundo};
        this.proponente = 0;
        this.partidasJugadas = 0;
    }

    /** Jugador que escribe la palabra secreta en la partida actual. */
    public Jugador getProponente() {
        return jugadores[proponente];
    }

    /** Jugador que adivina la palabra en la partida actual. */
    public Jugador getAdivinador() {
        return jugadores[1 - proponente];
    }

    /**
     * Anota el resultado de una partida y cambia los papeles. El punto es
     * para quien adivina si completa la palabra; si no, para quien propuso.
     */
    public void registrarPartida(boolean adivinada) {
        if (adivinada) {
            getAdivinador().sumarPunto();
        } else {
            getProponente().sumarPunto();
        }
        partidasJugadas++;
        proponente = 1 - proponente;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    /** La competición termina cuando un jugador llega a 3 puntos. */
    public boolean haTerminado() {
        return getGanador() != null;
    }

    /** Devuelve el ganador, o null si todavía no lo hay. */
    public Jugador getGanador() {
        for (Jugador jugador : jugadores) {
            if (jugador.getPuntos() >= PUNTOS_PARA_GANAR) {
                return jugador;
            }
        }
        return null;
    }

    /** Marcador en texto. Ejemplo: "Ana 2 - Bea 1". */
    public String marcador() {
        return jugadores[0].getNombre() + " " + jugadores[0].getPuntos() + " - "
                + jugadores[1].getNombre() + " " + jugadores[1].getPuntos();
    }
}
