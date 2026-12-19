package ahorcado;

/**
 * Uno de los dos jugadores de la competición.
 */
public class Jugador {

    private final String nombre;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
