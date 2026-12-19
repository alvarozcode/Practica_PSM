package ahorcado;

import java.util.HashSet;
import java.util.Set;

/**
 * Reglas de una partida: palabra secreta, letras usadas, fallos
 * y máximo de intentos.
 */
public class Juego {

    public static final int MAX_FALLOS = 6;

    private final Palabra palabra;
    private final Set<Character> usadas;
    private int fallos;

    public Juego(CatalogoPalabras catalogo) {
        this(new Palabra(catalogo.palabraAleatoria()));
    }

    public Juego(Palabra palabra) {
        this.palabra = palabra;
        this.usadas = new HashSet<>();
        this.fallos = 0;
    }

    /**
     * Juega una letra. Si ya se había dicho en esta partida no cambia nada;
     * si está en la palabra se revela, y si no, suma un fallo.
     */
    public ResultadoJugada jugarLetra(char letra) {
        if (!usadas.add(Character.toUpperCase(letra))) {
            return ResultadoJugada.REPETIDA;
        }
        if (palabra.contiene(letra)) {
            palabra.revelar(letra);
            return ResultadoJugada.ACIERTO;
        }
        fallos++;
        return ResultadoJugada.FALLO;
    }

    public int getFallos() {
        return fallos;
    }

    public Palabra getPalabra() {
        return palabra;
    }

    /** Victoria: se han acertado todas las letras de la palabra. */
    public boolean haGanado() {
        return palabra.estaCompleta();
    }

    /** Derrota: se han agotado los intentos sin adivinar la palabra. */
    public boolean haPerdido() {
        return !haGanado() && fallos >= MAX_FALLOS;
    }

    /** La partida sigue mientras no se gane ni se pierda. */
    public boolean enCurso() {
        return !haGanado() && !haPerdido();
    }
}
