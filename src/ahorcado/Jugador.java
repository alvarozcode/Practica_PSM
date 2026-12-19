package ahorcado;

/**
 * Uno de los dos jugadores de la competición, con sus puntos.
 */
public class Jugador {

    private final String nombre;
    private int puntos;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntos = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public void sumarPunto() {
        puntos++;
    }
}
